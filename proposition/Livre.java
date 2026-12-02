public class Livre extends Document implements Empruntable {
    private String auteur;
    private boolean disponible = true;

    public Livre() {
        super("Sans titre", 0);
    }

    public Livre(String titre) {
        this(titre, "Inconnu", 0);
    }

    public Livre(String titre, String auteur, int nombreDePages) {
        super(titre, nombreDePages);
        this.auteur = auteur;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    @Override
    public void emprunter() {
        if (disponible) {
            disponible = false;
            System.out.println(getTitre() + " a été emprunté.");
        } else {
            System.out.println(getTitre() + " n'est pas disponible.");
        }
    }

    @Override
    public void rendre() {
        disponible = true;
        System.out.println(getTitre() + " a été rendu.");
    }

    @Override
    public boolean estDisponible() {
        return disponible;
    }

    @Override
    public void afficher() {
        System.out.println("Livre : " + getTitre() + " de " + auteur
                + " (" + getNombreDePages() + " pages)");
    }
}
