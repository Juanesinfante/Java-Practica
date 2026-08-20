package Biblioteca.Entidades.Materials;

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
}
