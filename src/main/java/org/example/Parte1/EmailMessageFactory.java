package org.example.Parte1;

public class EmailMessageFactory extends MessageFactory{
    @Override
    public Message createMessage() {
        return new EmailMessage();
    }
}
