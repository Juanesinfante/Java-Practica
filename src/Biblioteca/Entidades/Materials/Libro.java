package Biblioteca.Entidades.Materials;

public class Libro extends Materiales {

    private int numPags;
    private String autor;
    private static final int MAX_LOANABLE_DAYS = 14;


    public Libro(int idMaterial, String tittleMaterial, boolean isAvailable, int numPags, String autor) {
        super(idMaterial, tittleMaterial, isAvailable);
        this.numPags = numPags;
        this.autor = autor;
    }

    public int getNumPags() {
        return numPags;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public int getMaxLoanableDays(){
        return MAX_LOANABLE_DAYS;
    }
}
