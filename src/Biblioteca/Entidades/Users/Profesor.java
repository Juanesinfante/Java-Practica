package Biblioteca.Entidades.Users;

import Biblioteca.Entidades.Materials.Materiales;

public class Profesor extends Usuario {
    private static final int MAX_BORROWED = 7;

    public Profesor(int idUser, String name) {
        super(idUser, name);
    }

    @Override
    protected void askMaterial(Materiales material) {

    }
}