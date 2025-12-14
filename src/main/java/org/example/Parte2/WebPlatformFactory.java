package org.example.Parte2;

import org.example.Parte1.MessageFactory;

public class WebPlatformFactory implements CrossPlatformFactory{

    @Override
    public Notifier createNotifier() {
        return new WebNotifier();
    }
}
