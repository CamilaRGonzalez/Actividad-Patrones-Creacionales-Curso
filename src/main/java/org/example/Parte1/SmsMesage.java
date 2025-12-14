package org.example.Parte1;

public class SmsMesage implements Message{
    @Override
    public void send() {
        System.out.println("Enviando SMS");
    }
}
