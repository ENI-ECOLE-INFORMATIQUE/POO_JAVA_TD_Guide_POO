public class Revue extends Document implements Reservable {
    private int numero;
    private boolean reservee = false;

    public Revue(String titre, int numero, int nombreDePages) {
        super(titre, nombreDePages);
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    @Override
    public void reserver() {
        reservee = true;
        System.out.println(getTitre() + " n°" + numero + " a été réservé.");
    }

    @Override
    public void annulerReservation() {
        reservee = false;
        System.out.println("Réservation de " + getTitre() + " annulée.");
    }

    public boolean estReservee() {
        return reservee;
    }

    @Override
    public void afficher() {
        System.out.println("Revue : " + getTitre() + " n°" + numero
                + " (" + getNombreDePages() + " pages)");
    }
}
