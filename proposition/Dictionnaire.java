public class Dictionnaire extends Document {
    private String langue;

    public Dictionnaire(String titre, String langue, int nombreDePages) {
        super(titre, nombreDePages);
        this.langue = langue;
    }

    public String getLangue() {
        return langue;
    }

    @Override
    public void afficher() {
        System.out.println("Dictionnaire : " + getTitre() + " (" + langue
                + ", " + getNombreDePages() + " pages)");
    }
}
