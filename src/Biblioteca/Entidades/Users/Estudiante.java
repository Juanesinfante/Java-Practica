package Biblioteca.Entidades.Users;

import Biblioteca.Entidades.Materials.Materiales;

public class Estudiante extends Usuario {
    private static final int MAX_BORROWED = 3;


    public Estudiante(int idUser, String name) {
        super(idUser,name);
    }

    @Override
    protected void askMaterial(Materiales material) {

    }
}
