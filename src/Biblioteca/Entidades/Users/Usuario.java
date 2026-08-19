package Biblioteca.Entidades.Users;

import Biblioteca.Entidades.Materials.Materiales;

public abstract class Usuario {
    private int idUser;
    private String name;
    private int borrowedBooksCount;

    public Usuario(int idUser, String name) {
        this.idUser = idUser;
        this.name = name;
    }

    protected abstract void askMaterial(Materiales material);

    protected void returnMaterial() {

    }
    protected int getBorrowedBooksCount() {
        return borrowedBooksCount;
    }

    protected void incrementBorrowedBooks() {
        borrowedBooksCount++;
    }

    protected void decrementBorrowedBooks() {
        borrowedBooksCount--;
    }
}
