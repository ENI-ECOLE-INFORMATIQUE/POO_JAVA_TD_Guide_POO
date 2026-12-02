import java.util.ArrayList;

/**
 * Gestion d'une bibliothèque : stocke une collection de {@link Document}
 * et offre des opérations pour les ajouter, les rechercher, les supprimer
 * et les emprunter.
 *
 * <p>Grâce au polymorphisme, la liste peut contenir n'importe quel type de
 * document ({@link Livre}, {@link Revue}, {@link Dictionnaire}...).</p>
 */
public class Bibliotheque {

    /** Liste dynamique des documents de la bibliothèque. */
    private ArrayList<Document> documents = new ArrayList<>();

    /**
     * Ajoute un document à la bibliothèque et affiche un message de confirmation.
     *
     * @param doc le document à ajouter
     */
    public void ajouter(Document doc) {
        documents.add(doc);
        System.out.println(doc.getTitre() + " ajouté à la bibliothèque.");
    }

    /**
     * Affiche le catalogue complet de la bibliothèque.
     * Pour chaque document, la méthode {@code afficher()} adaptée à son type
     * réel est appelée automatiquement (polymorphisme).
     */
    public void afficherTous() {
        System.out.println("--- Catalogue ---");
        for (Document d : documents) {
            d.afficher();
        }
    }

    /**
     * Recherche un document par son titre (comparaison avec {@code equals}).
     *
     * @param titre le titre exact recherché
     * @return le document trouvé, ou {@code null} si aucun document ne correspond
     */
    public Document chercherParTitre(String titre) {
        for (Document d : documents) {
            if (d.getTitre().equals(titre)) {
                return d;
            }
        }
        return null;
    }

    /**
     * Supprime un document de la bibliothèque à partir de son titre.
     *
     * @param titre le titre du document à supprimer
     * @return {@code true} si le document a été trouvé et supprimé,
     *         {@code false} sinon
     */
    public boolean supprimerParTitre(String titre) {
        Document trouve = chercherParTitre(titre);
        if (trouve != null) {
            documents.remove(trouve);
            System.out.println(titre + " retiré de la bibliothèque.");
            return true;
        }
        return false;
    }

    /**
     * Emprunte un document à partir de son titre.
     * Si le document implémente {@link Empruntable}, sa méthode
     * {@code emprunter()} est appelée ; sinon un message indique qu'il
     * n'est pas empruntable.
     *
     * @param titre le titre du document à emprunter
     * @return le document emprunté
     * @throws IllegalArgumentException si aucun document ne porte ce titre
     */
    public Document emprunterParTitre(String titre) {
        Document trouve = chercherParTitre(titre);
        if (trouve == null) {
            throw new IllegalArgumentException("Aucun document nommé : " + titre);
        }
        if (trouve instanceof Empruntable) {
            ((Empruntable) trouve).emprunter();
        } else {
            System.out.println(titre + " n'est pas empruntable.");
        }
        return trouve;
    }
}
