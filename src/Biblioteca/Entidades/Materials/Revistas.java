package Biblioteca.Entidades.Materials;

public class Revistas extends Materiales {

    private int numEdition;
    private String publicationMonth;
    private static final int MAX_LOANABLE_DAYS = 7;

    public Revistas(int idMaterial, String tittleMaterial, boolean isAvailable,
                    int numEdition, String publicationMonth)
    {
        super(idMaterial, tittleMaterial, isAvailable);
        this.numEdition = numEdition;
        this.publicationMonth = publicationMonth;
    }

    public int getNumEdition() {
        return numEdition;
    }

    public String getPublicationMonth() {
        return publicationMonth;
    }

    @Override
    public int getMaxLoanableDays(){
        return MAX_LOANABLE_DAYS;
    }
}
