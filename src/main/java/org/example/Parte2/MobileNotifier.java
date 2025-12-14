package org.example.Parte2;

import org.example.Parte1.Message;
import org.example.Parte1.MessageFactory;
import org.example.Parte1.SMSMessageFactory;

public class MobileNotifier implements Notifier{
    private final MessageFactory messageFactory;

    public MobileNotifier(){
        messageFactory = new SMSMessageFactory();
    }
    @Override
    public void displayNotification() {
        Message mensaje = messageFactory.createMessage();
        mensaje.send();
        System.out.println("Mostrando notificación en el celular");
    }
}
