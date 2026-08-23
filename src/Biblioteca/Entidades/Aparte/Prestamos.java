package Biblioteca.Entidades.Aparte;

import Biblioteca.Entidades.Materials.Materiales;
import Biblioteca.Entidades.Users.Usuario;

import java.time.LocalDate;

public class Prestamos {
    private Usuario userLoan;
    private Materiales materialLoan;
    private int idLoan;
    private LocalDate returnDay;


    public Prestamos(int idLoan, Materiales materialLoan, Usuario userLoan) {
        this.idLoan = idLoan;
        this.materialLoan = materialLoan;
        this.userLoan = userLoan;
        this.returnDay = LocalDate.now().plusDays(materialLoan.getMaxLoanableDays());
    }


    public Usuario getUserLoan() {
        return userLoan;
    }

    public Materiales getMaterialLoan() {
        return materialLoan;
    }

    public int getIdLoan() {
        return idLoan;
    }

    @Override
    public String toString() {
        return "Prestamos{" +
                "userLoan=" + userLoan +
                ", materialkLoan=" + materialLoan +
                ", idLoan=" + idLoan +
                '}';
    }

    public LocalDate getReturnDay() {
        return returnDay;
    }


}
