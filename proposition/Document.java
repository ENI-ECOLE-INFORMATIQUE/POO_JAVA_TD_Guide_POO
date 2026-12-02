public abstract class Document {
    private String titre;
    private int nombreDePages;

    public Document(String titre, int nombreDePages) {
        this.titre = titre;
        this.nombreDePages = nombreDePages;
    }

    public String getTitre() {
        return titre;
    }

    public int getNombreDePages() {
        return nombreDePages;
    }

    public abstract void afficher();
}
