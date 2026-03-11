package de.explore;

import jakarta.annotation.PostConstruct;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.longpolling.interfaces.LongPollingUpdateConsumer;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import io.quarkus.runtime.Startup;

@Singleton
@Startup
public class LookingForUpdates {

    @ConfigProperty(name = "telegram.bot.token")
    String botToken;

    @Inject
    Polling polling;

    @PostConstruct
    void init() {
        TelegramBotsLongPollingApplication botsApplication = new TelegramBotsLongPollingApplication();
        try {
            polling.init(botToken);
            LongPollingUpdateConsumer consumer = updates -> {
                for (var update : updates) {
                    polling.onUpdateReceived(update);
                }
            };
            botsApplication.registerBot(botToken, consumer);
            System.out.println("bot works");
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }
}