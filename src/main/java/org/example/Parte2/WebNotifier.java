package org.example.Parte2;

import org.example.Parte1.EmailMessageFactory;
import org.example.Parte1.Message;
import org.example.Parte1.MessageFactory;

public class WebNotifier implements Notifier {
    private final MessageFactory messageFactory;

    public WebNotifier(){
        messageFactory = new EmailMessageFactory();
    }
    @Override
    public void displayNotification() {
        Message mensaje = messageFactory.createMessage();
        mensaje.send();
        System.out.println("Mostrando notificación en la página web");
    }
}
