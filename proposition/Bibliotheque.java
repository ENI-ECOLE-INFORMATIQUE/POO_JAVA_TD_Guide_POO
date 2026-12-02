import java.util.ArrayList;

public class Bibliotheque {
    private ArrayList<Document> documents = new ArrayList<>();

    public void ajouter(Document doc) {
        documents.add(doc);
        System.out.println(doc.getTitre() + " ajouté à la bibliothèque.");
    }

    public void afficherTous() {
        System.out.println("--- Catalogue ---");
        for (Document d : documents) {
            d.afficher();
        }
    }

    public Document chercherParTitre(String titre) {
        for (Document d : documents) {
            if (d.getTitre().equals(titre)) {
                return d;
            }
        }
        return null;
    }

    public boolean supprimerParTitre(String titre) {
        Document trouve = chercherParTitre(titre);
        if (trouve != null) {
            documents.remove(trouve);
            System.out.println(titre + " retiré de la bibliothèque.");
            return true;
        }
        return false;
    }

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
