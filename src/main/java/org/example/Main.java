package org.example;

import org.example.Parte2.MobilePlatformFactory;
import org.example.Parte2.Notifier;
import org.example.Parte2.WebPlatformFactory;

public class Main {
    public static void main(String[] args) {
        //Notificar por celular
        MobilePlatformFactory fabricaMobile = new MobilePlatformFactory();
        Notifier notificador = fabricaMobile.createNotifier();
        notificador.displayNotification();

        //Notificar por web
        WebPlatformFactory fabricaWeb = new WebPlatformFactory();
        notificador = fabricaWeb.createNotifier();
        notificador.displayNotification();

    }
}