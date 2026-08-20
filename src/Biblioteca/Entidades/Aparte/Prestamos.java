package Biblioteca.Entidades.Aparte;

import Biblioteca.Entidades.Materials.Materiales;
import Biblioteca.Entidades.Users.Usuario;

public class Prestamos {
    Usuario userLoan;
    Materiales materialkLoan;
    private int idLoan;

    public Prestamos(int idLoan, Materiales materialkLoan, Usuario userLoan) {
        this.idLoan = idLoan;
        this.materialkLoan = materialkLoan;
        this.userLoan = userLoan;
    }


    public Usuario getUserLoan() {
        return userLoan;
    }

    public Materiales getMaterialkLoan() {
        return materialkLoan;
    }

    public int getIdLoan() {
        return idLoan;
    }

    @Override
    public String toString() {
        return "Prestamos{" +
                "userLoan=" + userLoan +
                ", materialkLoan=" + materialkLoan +
                ", idLoan=" + idLoan +
                '}';
    }


}
