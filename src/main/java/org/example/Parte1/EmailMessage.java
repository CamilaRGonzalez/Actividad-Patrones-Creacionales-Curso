package org.example.Parte1;

public class EmailMessage implements Message{
    @Override
    public void send() {
        System.out.println("Enviando email");
    }
}
