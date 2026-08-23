package Biblioteca.Entidades.Users;

import Biblioteca.Entidades.Aparte.Libreria;
import Biblioteca.Entidades.Aparte.Prestamos;
import Biblioteca.Entidades.Materials.Materiales;
import Biblioteca.Excepciones.ExcesoMaterialesPrestadosException;
import Biblioteca.Excepciones.MaterialNoDisponibleException;
import Biblioteca.Interfaces.Notificaciones;

import java.util.Objects;

public abstract class Usuario {
    private int idUser;
    private String name;
    private int borrowedBooksCount;
    private Notificaciones preferredNotifier;

    public Usuario(int idUser, String name , Notificaciones preferredNotifier ) {
        this.idUser = idUser;
        this.name = name;
        this.preferredNotifier = preferredNotifier;
    }

    public abstract void askMaterial(Materiales materialToLoan) throws ExcesoMaterialesPrestadosException, MaterialNoDisponibleException;

    public void setBorrowedBooksCount(int borrowedBooksCount) {
        this.borrowedBooksCount = borrowedBooksCount;
    }

    public void returnMaterial(Materiales materialToReturn, Libreria library, int idLoan) {

        for (int i = 0; i < library.getLibraryMaterialsList().size(); i++) {
            if (library.getLibraryMaterialsList().get(i).getIdMaterial() == materialToReturn.getIdMaterial()){
                materialToReturn.setAvailable(true);
                decrementBorrowedBooks();
                library.removeLoan(idLoan);
                System.out.println("Se ha devuelto el libro con exito");
            }
        }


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

    public int getIdUser() {
        return idUser;
    }

    public String getName() {
        return name;
    }

    public void receiveLoanReminder(String message) {
        preferredNotifier.send(message); // no le importa si es email, SMS o WhatsApp
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return getIdUser() == usuario.getIdUser();
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getIdUser());
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "idUser=" + idUser +
                ", name='" + name + '\'' +
                ", borrowedBooksCount=" + borrowedBooksCount +
                ", preferredNotifier=" + preferredNotifier +
                '}';
    }
}


