/**
 * Programme de démonstration de l'application de gestion de bibliothèque.
 *
 * <p>Il crée une {@link Bibliotheque}, y ajoute différents types de documents
 * ({@link Livre}, {@link Revue}, {@link Dictionnaire}), puis teste le
 * catalogue, l'emprunt, la réservation, la gestion d'exception et la
 * suppression.</p>
 */
public class Main {

    /**
     * Point d'entrée du programme.
     *
     * @param args arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        Bibliotheque biblio = new Bibliotheque();

        biblio.ajouter(new Livre("Le Petit Prince", "Antoine de Saint-Exupéry", 96));
        biblio.ajouter(new Revue("Science & Vie", 1523, 120));
        biblio.ajouter(new Dictionnaire("Larousse", "français", 1500));

        biblio.afficherTous();

        Empruntable doc = (Empruntable) biblio.chercherParTitre("Le Petit Prince");
        doc.emprunter();
        doc.emprunter();
        System.out.println("Disponible ? " + doc.estDisponible());
        doc.rendre();

        Revue revue = (Revue) biblio.chercherParTitre("Science & Vie");
        revue.reserver();
        revue.annulerReservation();

        try {
            biblio.emprunterParTitre("Le Seigneur des Anneaux");
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur attrapée : " + e.getMessage());
        }

        biblio.supprimerParTitre("Larousse");
        biblio.afficherTous();
    }
}
