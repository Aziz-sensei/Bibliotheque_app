# Bibliothèque - Gestion de Bibliothèque

Application Java avec interface CLI pour gérer une bibliothèque.

## Fonctionnalités

- Gestion des livres et exemplaires
- Gestion des membres
- Système d'emprunt/retour
- Calcul automatique des amendes (0.50€/jour de retard)
- Recherche par titre, auteur ou ISBN
- Statistiques

## Structure du Projet

```
Bibliotheque_app/
├── src/
│   ├── Main.java           # Point d'entrée
│   ├── db/
│   │   └── Database.java        # Base de données en mémoire
│   ├── model/
│   │   ├── Livre.java       # Livre
│   │   ├── Membre.java      # Membre
│   │   ├── Exemplaire.java  # Exemplaire physique
│   │   ├── Emprunt.java    # Emprunt
│   │   └── Caisse.java      # Gestion des amendes
│   └── service/
│       └── Bibliotheque.java    # Logique métier
├── out/                    # Fichiers compilés
└── README.md
```

## Prérequis

- Java JDK 8+

## Compilation

```bash
javac -d out src/model/*.java src/db/*.java src/service/*.java src/Main.java
```

## Exécution

```bash
ajoute 
```

## Utilisation

```
=== GESTION DE BIBLIOTHÈQUE ===

--- MENU ---
1. Afficher les livres
2. Afficher les membres
3. Afficher les emprunts
4. Ajouter un livre
5. Inscrire un membre
6. Effectuer un emprunt
7. Retourner un livre
8. Rechercher
9. Statistiques
10. Emprunts en retard
0. Quitter
```

### Exemples

**Ajouter un livre:**
```
Choix: 4
ISBN: 978-2-01-000000-0
Titre: Hamlet
Auteur: William Shakespeare
Éditeur: Folio
Année: 1603
Genre: Théâtre
Nb pages: 160
Nb exemplaires: 2
```

**Inscrire un membre:**
```
Choix: 5
Nom: Durant
Prénom: Pierre
Email: pierre.durant@email.com
Téléphone: 06-00-00-00-00
```

**Emprunter:**
```
Choix: 6
ID membre: 1
ID exemplaire: 1
```

**Retourner:**
```
Choix: 7
ID emprunt: 1
```

## Règles de Gestion

- Maximum **3 emprunts actifs** par membre
- Emprunts en retard **non autorisés**
- Durée emprunt: **14 jours**
- Amende: **0.50€/jour** de retard

## Données de Test

| ID | Titre | Auteur | Exemplaires |
|----|-------|--------|-------------|
| 1 | Les Misérables | Victor Hugo | 2/2 |
| 2 | 1984 | George Orwell | 1/1 |
| 3 | Le Petit Prince | Saint-Exupéry | 1/1 |

| ID | Membre | Email |
|----|--------|-------|
| 1 | Marie Dupont | marie.dupont@email.com |
| 2 | Jean Martin | jean.martin@email.com |

## Note

Les données sont stockées en mémoire (non persistantes). 
À chaque lancement, les données sont réinitialisées avec les données de test.
