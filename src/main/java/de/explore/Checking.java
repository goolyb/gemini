package de.explore;

import org.telegram.telegrambots.meta.api.objects.Update;

public class Checking {

    public void check(Update update) {
        if (update != null && update.hasMessage() && update.getMessage().hasText()) {
            System.out.println("MESSAGE: " + update.getMessage().getText());
        }
    }
}
