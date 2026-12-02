/**
 * Contrat de comportement pour tout document pouvant être emprunté
 * dans la bibliothèque (par exemple un {@link Livre}).
 *
 * <p>Toute classe qui implémente cette interface s'engage à fournir
 * les trois méthodes : {@link #emprunter()}, {@link #rendre()} et
 * {@link #estDisponible()}.</p>
 */
public interface Empruntable {

    /**
     * Emprunte le document s'il est disponible, sinon affiche un message
     * indiquant qu'il n'est pas disponible.
     */
    void emprunter();

    /**
     * Rend le document : il redevient disponible pour un nouvel emprunt.
     */
    void rendre();

    /**
     * Indique si le document est actuellement disponible à l'emprunt.
     *
     * @return {@code true} si le document est disponible, {@code false} sinon
     */
    boolean estDisponible();
}
