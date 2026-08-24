package Biblioteca.Ejecutable;

import Biblioteca.Entidades.Aparte.Libreria;
import Biblioteca.Entidades.Materials.Libro;
import Biblioteca.Entidades.Materials.Materiales;
import Biblioteca.Entidades.Materials.Revistas;
import Biblioteca.Entidades.Notificaciones.NotificacionesEmail;
import Biblioteca.Entidades.Notificaciones.NotificacionesSms;
import Biblioteca.Entidades.Users.Estudiante;
import Biblioteca.Entidades.Users.Profesor;
import Biblioteca.Entidades.Users.Usuario;
import Biblioteca.Excepciones.ExcesoMaterialesPrestadosException;
import Biblioteca.Excepciones.MaterialNoDisponibleException;
import Biblioteca.Interfaces.Notificaciones;

public class MainB {
    public static void main(String[] args) throws MaterialNoDisponibleException, ExcesoMaterialesPrestadosException {
        System.out.println("Bienvenido al sistema de gestion de biblioteca");
        Libreria library = new Libreria("La libreria magica");
        Notificaciones email = new NotificacionesEmail();
        Notificaciones sms = new NotificacionesSms();

        Usuario student = new Estudiante(1, "Ximena", email);
        Usuario profesor = new Profesor(2, "Juan", sms);
        library.addUserToLibrary(student);
        library.addUserToLibrary(profesor);

        Materiales book = new Libro(1,"Percy Jakson 1" ,
                true , 285, "Rick Riordan");

        Materiales magazine = new Revistas(2, "Semana",
                true , 23, "Abril" );


        library.addMaterial(book);
        library.addMaterial(magazine);

        library.addLoan(book, student);

        library.notifyUpcomingDueDate(profesor, "Recuerda devolver el libro");

        System.out.println("finish");
    }
}
