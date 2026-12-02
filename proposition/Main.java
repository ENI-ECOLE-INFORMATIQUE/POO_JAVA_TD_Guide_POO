public class Main {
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
