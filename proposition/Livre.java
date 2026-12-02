/**
 * Livre de la bibliothèque.
 *
 * <p>Un livre est un {@link Document} qui possède en plus un auteur, et qui
 * peut être emprunté : il implémente donc l'interface {@link Empruntable}.</p>
 *
 * <p>Trois constructeurs sont proposés (surcharge) pour créer un livre
 * selon les informations disponibles.</p>
 */
public class Livre extends Document implements Empruntable {

    /** Auteur du livre. */
    private String auteur;

    /** Indique si le livre est actuellement disponible à l'emprunt. */
    private boolean disponible = true;

    /**
     * Construit un livre vide (sans titre, sans auteur, 0 page).
     * Utile quand on veut remplir les informations plus tard.
     */
    public Livre() {
        super("Sans titre", 0);
    }

    /**
     * Construit un livre avec un titre uniquement.
     * L'auteur vaut « Inconnu » et le nombre de pages 0.
     *
     * @param titre le titre du livre
     */
    public Livre(String titre) {
        this(titre, "Inconnu", 0);
    }

    /**
     * Construit un livre complet.
     *
     * @param titre         le titre du livre
     * @param auteur        l'auteur du livre
     * @param nombreDePages le nombre de pages du livre
     */
    public Livre(String titre, String auteur, int nombreDePages) {
        super(titre, nombreDePages);
        this.auteur = auteur;
    }

    /**
     * Retourne l'auteur du livre.
     *
     * @return l'auteur du livre
     */
    public String getAuteur() {
        return auteur;
    }

    /**
     * Modifie l'auteur du livre.
     *
     * @param auteur le nouvel auteur du livre
     */
    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    /**
     * Emprunte le livre s'il est disponible et le rend indisponible.
     * Si le livre est déjà emprunté, affiche un message d'indisponibilité.
     */
    @Override
    public void emprunter() {
        if (disponible) {
            disponible = false;
            System.out.println(getTitre() + " a été emprunté.");
        } else {
            System.out.println(getTitre() + " n'est pas disponible.");
        }
    }

    /**
     * Rend le livre : il redevient disponible à l'emprunt.
     */
    @Override
    public void rendre() {
        disponible = true;
        System.out.println(getTitre() + " a été rendu.");
    }

    /**
     * Indique si le livre est actuellement disponible à l'emprunt.
     *
     * @return {@code true} si le livre est disponible, {@code false} s'il est emprunté
     */
    @Override
    public boolean estDisponible() {
        return disponible;
    }

    /**
     * Affiche les informations du livre : titre, auteur et nombre de pages.
     */
    @Override
    public void afficher() {
        System.out.println("Livre : " + getTitre() + " de " + auteur
                + " (" + getNombreDePages() + " pages)");
    }
}
