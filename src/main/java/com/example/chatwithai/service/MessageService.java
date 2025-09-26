package com.example.chatwithai.service;

import org.jvnet.hk2.annotations.Service;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

@Service
public class MessageService {

    public SendMessage messageReceiver(Update update) {
        if(update.hasMessage() && update.getMessage().hasText()) {
            var text = update.getMessage().getText();
            var chatId = update.getMessage().getChatId();
            var name = update.getMessage().getChat().getFirstName();

            String responseText;
            switch (text) {
                case "/start" -> responseText = String.format("Привет %s! Я твой помощник", name);
                case "/stop" -> responseText = String.format("До новых встречь %s!", name);
                default -> responseText = "Я пока не знаю такой команды( Введи /start или /stop ";
            }
            var message = new SendMessage();
            message.setChatId(chatId);
            message.setText(responseText);
            return message;
        }
    return  null;
    }
}
