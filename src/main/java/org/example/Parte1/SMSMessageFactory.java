package org.example.Parte1;

public class SMSMessageFactory extends MessageFactory{
    @Override
    public Message createMessage() {
        return new SmsMesage();
    }
}
