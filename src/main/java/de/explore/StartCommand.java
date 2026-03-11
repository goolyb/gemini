package de.explore;

import org.telegram.telegrambots.meta.api.objects.Update;

public class StartCommand {

    public String consume(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String messageText = update.getMessage().getText();

            if ("/start".equals(messageText)) {
                return "Hi, I'm Gemini, you can ask me something";
            }
        }
        return null;
    }
}
