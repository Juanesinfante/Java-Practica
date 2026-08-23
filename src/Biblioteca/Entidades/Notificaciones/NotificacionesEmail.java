package Biblioteca.Entidades.Notificaciones;

import Biblioteca.Interfaces.Notificaciones;

public class NotificacionesEmail implements Notificaciones {


    private String emailAdress;

    @Override
    public void send(String message) {
        System.out.println("Enviando emial a: " + emailAdress + ":" + message);
    }
}
