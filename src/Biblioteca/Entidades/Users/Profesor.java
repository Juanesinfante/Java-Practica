package Biblioteca.Entidades.Users;

import Biblioteca.Entidades.Materials.Materiales;
import Biblioteca.Excepciones.ExcesoMaterialesPrestadosException;
import Biblioteca.Excepciones.MaterialNoDisponibleException;
import Biblioteca.Interfaces.Notificaciones;

public class Profesor extends Usuario {
    private static final int MAX_LOANABLE = 7;

    public Profesor(int idUser, String name, Notificaciones preferredNotifier) {
        super(idUser,name,  preferredNotifier);
    }

    @Override
    public void askMaterial(Materiales material) throws ExcesoMaterialesPrestadosException, MaterialNoDisponibleException {
        int borrowedbooks = getBorrowedBooksCount();
        if (material.isAvailable() && borrowedbooks < MAX_LOANABLE){
            incrementBorrowedBooks();
            material.setAvailable(false);
            System.out.println("Si se puede pedir");
        } else if (getBorrowedBooksCount() >= MAX_LOANABLE) {
            throw new ExcesoMaterialesPrestadosException("El profesor ya pidio 7 libros");
        } else if (!material.isAvailable()) {
            throw new MaterialNoDisponibleException("El material ya ha sido prestado");
        }
    }
}
