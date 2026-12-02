# TD guidé — Découvrir la POO en Java

TD progressif et guidé pas à pas pour des débutants, construit autour d'un fil rouge unique :
**la gestion d'une petite bibliothèque** (livres, revues, dictionnaires, emprunts...).

## 📄 Contenu du dépôt

| Élément | Description |
|---|---|
| [`TD_POO_Java_Recapitulatif.pdf`](TD_POO_Java_Recapitulatif.pdf) | Le TD complet en PDF (15 pages, mise en page bleue) : contexte, code expliqué étape par étape, points à retenir et exercices |
| [`proposition/`](proposition/) | Le code Java complet de l'application, entièrement documenté en Javadoc — à utiliser comme proposition de correction |

## 🎯 Objectif pédagogique

Comprendre les notions fondamentales de la **programmation orientée objet en Java** :

| Partie | Notion abordée | Ce qu'on construit |
|---|---|---|
| 1 | Classe et objet | Une classe `Livre` |
| 2 | Encapsulation | Attributs privés + getters/setters |
| 3 | Constructeurs, `this` | Plusieurs façons de créer un livre |
| 4 | Héritage | `Document`, puis `Livre` et `Revue` qui en héritent |
| 5 | Classe abstraite et polymorphisme | La classe `Document` commune |
| 6 | Les interfaces | `Empruntable` et `Reservable` |
| 7 | Les collections | `Bibliotheque` avec une `ArrayList` |
| 8 | Les exceptions | `throw` / `try` / `catch` |

## 📖 Comment utiliser le TD (stagiaires)

1. Ouvrir le PDF `TD_POO_Java_Recapitulatif.pdf`.
2. Lire chaque partie dans l'ordre et **coder en même temps** dans son IDE (IntelliJ recommandé).
3. Tester chaque partie avec un `main` avant de passer à la suivante.
4. Faire l'exercice proposé à la fin de chaque partie.
5. Comparer son code avec la solution dans `proposition/` si besoin.

## 💻 Compiler et exécuter la proposition

Prérequis : un JDK installé (Java 17 ou supérieur).

```bash
cd proposition/
javac *.java   # compile tous les fichiers
java Main      # exécute la démonstration
```

Pour générer la documentation Javadoc :

```bash
javadoc -encoding UTF-8 -d doc *.java
# puis ouvrir doc/index.html dans un navigateur
```

## 🗂️ Architecture du code (`proposition/`)

```
Document (abstract)          ← classe mère : titre, nombreDePages, afficher()
├── Livre implements Empruntable
├── Revue implements Reservable
└── Dictionnaire

Empruntable (interface)      ← emprunter(), rendre(), estDisponible()
Reservable (interface)       ← reserver(), annulerReservation()

Bibliotheque                 ← ArrayList<Document> + recherche / suppression / emprunt
Main                         ← programme de démonstration
```

## ✅ Notions Java abordées

`class` · `new` · attributs · méthodes · `private` · getters/setters · constructeurs et surcharge · `this` · `extends` · `super(...)` · `@Override` · `abstract` · polymorphisme · `interface` / `implements` · `ArrayList<T>` · boucle `for-each` · `equals` · `instanceof` · `throw` / `try` / `catch` · Javadoc

## 📝 Historique du dépôt

- `3d940d0` — Ajout du TD guidé en PDF (15 pages, thème bleu)
- `4b2843a` — Ajout du code Java complet dans `proposition/`
- `1205d2a` — Javadoc complète sur tous les fichiers Java
