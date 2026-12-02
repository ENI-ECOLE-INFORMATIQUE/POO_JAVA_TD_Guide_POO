/**
 * Revue (magazine) de la bibliothèque.
 *
 * <p>Une revue est un {@link Document} qui possède en plus un numéro, et qui
 * peut être réservée : elle implémente donc l'interface {@link Reservable}.</p>
 */
public class Revue extends Document implements Reservable {

    /** Numéro de la revue (ex. 1523). */
    private int numero;

    /** Indique si la revue est actuellement réservée. */
    private boolean reservee = false;

    /**
     * Construit une revue complète.
     *
     * @param titre         le titre de la revue
     * @param numero        le numéro de la revue
     * @param nombreDePages le nombre de pages de la revue
     */
    public Revue(String titre, int numero, int nombreDePages) {
        super(titre, nombreDePages);
        this.numero = numero;
    }

    /**
     * Retourne le numéro de la revue.
     *
     * @return le numéro de la revue
     */
    public int getNumero() {
        return numero;
    }

    /**
     * Réserve la revue et affiche un message de confirmation.
     */
    @Override
    public void reserver() {
        reservee = true;
        System.out.println(getTitre() + " n°" + numero + " a été réservé.");
    }

    /**
     * Annule la réservation de la revue et affiche un message de confirmation.
     */
    @Override
    public void annulerReservation() {
        reservee = false;
        System.out.println("Réservation de " + getTitre() + " annulée.");
    }

    /**
     * Indique si la revue est actuellement réservée.
     *
     * @return {@code true} si la revue est réservée, {@code false} sinon
     */
    public boolean estReservee() {
        return reservee;
    }

    /**
     * Affiche les informations de la revue : titre, numéro et nombre de pages.
     */
    @Override
    public void afficher() {
        System.out.println("Revue : " + getTitre() + " n°" + numero
                + " (" + getNombreDePages() + " pages)");
    }
}
