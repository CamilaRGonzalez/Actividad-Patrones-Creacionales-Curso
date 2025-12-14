package org.example.Parte2;

import org.example.Parte1.EmailMessageFactory;
import org.example.Parte1.MessageFactory;
import org.example.Parte1.SMSMessageFactory;

public class MobilePlatformFactory implements CrossPlatformFactory{
    @Override
    public Notifier createNotifier() {
        return new MobileNotifier();
    }
}
