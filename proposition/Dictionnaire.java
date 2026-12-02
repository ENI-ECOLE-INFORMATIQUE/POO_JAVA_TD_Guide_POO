/**
 * Dictionnaire de la bibliothèque.
 *
 * <p>Un dictionnaire est un {@link Document} qui possède en plus une langue
 * (ex. « français »). Il n'est ni empruntable ni réservable dans cette
 * application.</p>
 */
public class Dictionnaire extends Document {

    /** Langue du dictionnaire (ex. « français », « anglais »). */
    private String langue;

    /**
     * Construit un dictionnaire complet.
     *
     * @param titre         le titre du dictionnaire
     * @param langue        la langue du dictionnaire
     * @param nombreDePages le nombre de pages du dictionnaire
     */
    public Dictionnaire(String titre, String langue, int nombreDePages) {
        super(titre, nombreDePages);
        this.langue = langue;
    }

    /**
     * Retourne la langue du dictionnaire.
     *
     * @return la langue du dictionnaire
     */
    public String getLangue() {
        return langue;
    }

    /**
     * Affiche les informations du dictionnaire : titre, langue et nombre de pages.
     */
    @Override
    public void afficher() {
        System.out.println("Dictionnaire : " + getTitre() + " (" + langue
                + ", " + getNombreDePages() + " pages)");
    }
}
