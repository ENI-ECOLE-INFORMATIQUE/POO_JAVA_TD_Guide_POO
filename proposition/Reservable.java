/**
 * Contrat de comportement pour tout document pouvant être réservé
 * dans la bibliothèque (par exemple une {@link Revue}).
 *
 * <p>La réservation ne rend pas le document indisponible à la lecture :
 * elle signale simplement qu'un exemplaire est mis de côté.</p>
 */
public interface Reservable {

    /**
     * Réserve le document et affiche un message de confirmation.
     */
    void reserver();

    /**
     * Annule la réservation du document et affiche un message de confirmation.
     */
    void annulerReservation();
}
