package Biblioteca.Entidades.Materials;

import java.util.Objects;

public abstract class Materiales {

    private int IdMaterial;
    private String tittleMaterial;
    private  boolean isAvailable;
    private int borrowedDaysCounter = 0;

    public Materiales(int idMaterial, String tittleMaterial, boolean isAvailable) {
        IdMaterial = idMaterial;
        this.tittleMaterial = tittleMaterial;
        this.isAvailable = isAvailable;
    }

    public int getIdMaterial() {
        return IdMaterial;
    }

    public String getTittleMaterial() {
        return tittleMaterial;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    protected void setBorrowedDaysCounter(int borrowedDaysCounter) {
        this.borrowedDaysCounter = borrowedDaysCounter;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Materiales that = (Materiales) o;
        return getIdMaterial() == that.getIdMaterial();
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getIdMaterial());
    }

    @Override
    public String toString() {
        return "Materiales{" +
                "IdMaterial=" + IdMaterial +
                ", tittleMaterial='" + tittleMaterial + '\'' +
                ", isAvailable=" + isAvailable +
                ", borrowedDaysCounter=" + borrowedDaysCounter +
                '}';
    }

    public abstract int getMaxLoanableDays();
}
