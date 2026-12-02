# Proposition — code complet de l'application

Code Java complet correspondant au TD guidé (état final après les 8 parties, exercices inclus).

## Fichiers

| Fichier | Rôle |
|---|---|
| `Document.java` | Classe abstraite mère (titre, nombre de pages, `afficher()` abstraite) |
| `Livre.java` | Livre empruntable (`extends Document implements Empruntable`) |
| `Revue.java` | Revue réservable (`extends Document implements Reservable`) |
| `Dictionnaire.java` | Dictionnaire (`extends Document`) |
| `Empruntable.java` | Interface : `emprunter()`, `rendre()`, `estDisponible()` |
| `Reservable.java` | Interface : `reserver()`, `annulerReservation()` |
| `Bibliotheque.java` | Gestion de la collection de documents + exceptions |
| `Main.java` | Programme de démonstration |

## Compiler et exécuter

```bash
javac *.java
java Main
```
