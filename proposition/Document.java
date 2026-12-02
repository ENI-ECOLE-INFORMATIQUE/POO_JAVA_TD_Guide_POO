/**
 * Classe abstraite représentant un document quelconque d'une bibliothèque
 * (livre, revue, dictionnaire...).
 *
 * <p>Elle factorise les attributs communs à tous les documents : le titre et
 * le nombre de pages. Comme elle est abstraite, on ne peut pas créer de
 * {@code Document} directement avec {@code new} : seules ses classes filles
 * concrètes ({@link Livre}, {@link Revue}, {@link Dictionnaire}) peuvent
 * être instanciées.</p>
 *
 * <p>Chaque type de document fournit sa propre version de la méthode
 * {@link #afficher()} : c'est le polymorphisme.</p>
 */
public abstract class Document {

    /** Titre du document. */
    private String titre;

    /** Nombre de pages du document. */
    private int nombreDePages;

    /**
     * Construit un document avec un titre et un nombre de pages.
     *
     * @param titre         le titre du document
     * @param nombreDePages le nombre de pages du document
     */
    public Document(String titre, int nombreDePages) {
        this.titre = titre;
        this.nombreDePages = nombreDePages;
    }

    /**
     * Retourne le titre du document.
     *
     * @return le titre du document
     */
    public String getTitre() {
        return titre;
    }

    /**
     * Retourne le nombre de pages du document.
     *
     * @return le nombre de pages
     */
    public int getNombreDePages() {
        return nombreDePages;
    }

    /**
     * Affiche les informations du document sur la console.
     * Chaque classe fille redéfinit cette méthode à sa manière.
     */
    public abstract void afficher();
}
