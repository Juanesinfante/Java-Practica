package Biblioteca.Entidades.Notificaciones;

import Biblioteca.Interfaces.Notificaciones;

public class NotificacionesSms implements Notificaciones {
    private String phoneNumber;

    @Override
    public void message(String message) {
        System.out.println("Enviando SMS a " + phoneNumber + ": " + message);
    }
}
