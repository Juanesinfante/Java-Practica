package Biblioteca.Ejecutable;

import Biblioteca.Entidades.Aparte.Libreria;
import Biblioteca.Entidades.Materials.Materiales;
import Biblioteca.Entidades.Users.Estudiante;
import Biblioteca.Entidades.Users.Profesor;
import Biblioteca.Entidades.Users.Usuario;

public class MainB {
    public static void main(String[] args) {
        System.out.println("Bienvenido al sistema de gestion de biblioteca");
        Libreria library = new Libreria("La libreria magica");

        Usuario student = new Estudiante(1, "Ximena");
        Usuario profesor = new Profesor(2, "Juan");

       library.addUserToLibrary(student);
       library.addUserToLibrary(profesor);
    }
}
