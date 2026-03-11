package de.explore;

import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.control.ActivateRequestContext;

@ApplicationScoped
public class Polling {

    private final ChatAiService chatAiService;
    private final StartCommand startCommand = new StartCommand();
    private OkHttpTelegramClient telegramClient;

    public Polling(ChatAiService chatAiService) {
        this.chatAiService = chatAiService;
    }

    public void init(String botToken) {
        this.telegramClient = new OkHttpTelegramClient(botToken);
    }

    @ActivateRequestContext
    public void onUpdateReceived(Update update) {

        if (!update.hasMessage() || !update.getMessage().hasText()){
            return;
        }

        Checking checking = new Checking();
        checking.check(update);
        String text = update.getMessage().getText();
        Long chatId = update.getMessage().getChatId();  
        String reply = startCommand.consume(update);

        System.out.println("bot works 2");

        if (reply == null) {
            System.out.println("Calling Gemini with: " + text);
            try {
                reply = chatAiService.chat(text);
                System.out.println("Gemini replied: " + reply);
            } catch (Exception e) {
                System.out.println("Gemini error: " + e.getMessage());
                reply = "Ошибка Gemini";
            }
        }
        if (reply != null) {
            SendMessage message = SendMessage.builder()
                    .chatId(chatId)
                    .text(reply)
                    .build();
        
            try {
                telegramClient.execute(message);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}