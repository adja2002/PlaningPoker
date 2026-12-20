# Planning Poker

[![CI](https://github.com/adja2002/PlaningPoker/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/adja2002/PlaningPoker/actions/workflows/ci.yml)

Projet académique réalisé dans le cadre du cours de Conception Agile de Projets Informatiques (CAPI), en Master 1 Informatique à l'Université Lumière Lyon 2.

L'application permet à une équipe d'estimer la difficulté des fonctionnalités d'un projet en utilisant la méthode du Planning Poker.

Les joueurs votent à tour de rôle sur le même appareil. Ils peuvent sauvegarder une partie, la reprendre et télécharger les estimations finales au format JSON.

## Technologies utilisées

- Java 21
- Spring Boot 4.1.2
- Maven
- Thymeleaf
- HTML, CSS et JavaScript
- Jackson pour la gestion des fichiers JSON
- JUnit Jupiter pour les tests
- GitHub Actions pour l'intégration continue
- JavaDoc pour la documentation du code

## Prérequis

- Java 21 (JDK)
- Git
- Un navigateur web
- Une connexion Internet pour télécharger les dépendances lors du premier lancement

Le projet utilise Maven Wrapper. Il n'est donc pas nécessaire d'installer Maven séparément.

## Installation

Cloner le dépôt :

```bash
git clone https://github.com/adja2002/PlaningPoker.git
```

Se placer dans le dossier du projet :

```bash
cd PlaningPoker
```

Vérifier la version de Java :

```bash
java -version
```

## Lancer l'application

### Sous Windows (PowerShell)

```powershell
.\mvnw.cmd spring-boot:run
```

### Sous Linux ou macOS

```bash
chmod +x mvnw
./mvnw spring-boot:run
```

Une fois l'application démarrée, ouvrir le navigateur à l'adresse suivante :

[http://localhost:8080](http://localhost:8080)

Pour arrêter l'application, utiliser `Ctrl + C` dans le terminal.

## Lancer les tests

### Sous Windows (PowerShell)

```powershell
.\mvnw.cmd clean test
```

### Sous Linux ou macOS

```bash
chmod +x mvnw
./mvnw clean test
```

Les résultats des tests sont affichés dans le terminal.

Les rapports de tests sont disponibles dans le dossier :

```text
target/surefire-reports/
```

## Fonctionnalités

- Choisir le nombre de joueurs.
- Saisir les pseudos des joueurs.
- Choisir une règle de validation.
- Charger un backlog au format JSON.
- Voter à tour de rôle sans voir les votes des autres joueurs.
- Révéler les votes lorsque tous les joueurs ont voté.
- Recommencer un tour en cas de désaccord.
- Passer à la fonctionnalité suivante après validation.
- Sauvegarder une partie avec la carte café.
- Reprendre une partie sauvegardée.
- Afficher le bilan des estimations.
- Télécharger les résultats au format JSON.

## Utilisation

### Commencer une nouvelle partie

1. Ouvrir http://localhost:8080.
2. Choisir le nombre de joueurs.
3. Saisir le pseudo de chaque joueur.
4. Choisir la règle de validation.
5. Charger un fichier backlog au format JSON.
6. Cliquer sur « Commencer le vote ».
7. Chaque joueur choisit une carte à son tour.
8. Les votes sont révélés lorsque tous les joueurs ont voté.
9. Si l'estimation est validée, passer à la fonctionnalité suivante.
10. Une fois toutes les fonctionnalités estimées, télécharger les résultats.

### Reprendre une partie

1. Ouvrir la page d'accueil.
2. Aller dans la section « Reprendre une partie ».
3. Sélectionner le fichier de sauvegarde JSON.
4. Cliquer sur « Reprendre la partie ».

La partie reprend avec les mêmes joueurs, la même règle, les estimations précédentes et la fonctionnalité en cours.

## Règles de validation

La règle est choisie depuis le menu de configuration avant le chargement du backlog.

### Règle stricte

Tous les joueurs doivent choisir la même valeur pour valider une estimation.

Exemple :

| Votes | Résultat |
|---|---|
| 5, 5, 5 | Estimation validée à 5 |
| 3, 5, 8 | Nouveau tour |

### Règle médiane

Au premier tour de chaque fonctionnalité, l'unanimité est obligatoire.

À partir du deuxième tour, les votes numériques sont triés dans l'ordre croissant et la valeur centrale est retenue.

Lorsque le nombre de votes est pair, la plus grande des deux valeurs centrales est retenue.

| Tour | Votes | Résultat |
|---|---|---|
| 1 | 3, 5, 8 | Nouveau tour |
| 2 | 3, 5, 8 | Estimation validée à 5 |
| 2 | 3, 5, 8, 13 | Estimation validée à 8 |

Le numéro du tour revient à 1 pour chaque nouvelle fonctionnalité.

## Cartes disponibles

Les cartes utilisées sont :

`0`, `1/2`, `1`, `2`, `3`, `5`, `8`, `13`, `20`, `40`, `100`, `?`, `café`.

### Cartes spéciales

- La carte `?` permet de demander des précisions et entraîne un nouveau tour.
- Si tous les joueurs choisissent la carte `café`, l'application propose de télécharger une sauvegarde.
- Si seulement une partie des joueurs choisit la carte `café`, un nouveau tour est nécessaire.

## Format des fichiers JSON

Les fichiers d'exemple sont disponibles dans le dossier [exemples](exemples/).

### 1. Backlog

Le backlog contient le nom du projet et la liste des fonctionnalités à estimer.

Exemple : [backlog.json](exemples/backlog.json)

```json
{
  "projet": "Bibliothèque en ligne",
  "fonctionnalites": [
    {
      "id": "F1",
      "titre": "Rechercher un livre par titre"
    },
    {
      "id": "F2",
      "titre": "Emprunter un livre disponible"
    },
    {
      "id": "F3",
      "titre": "Recevoir un rappel avant la date de retour"
    }
  ]
}
```

- `projet` : nom du projet.
- `fonctionnalites` : liste des fonctionnalités.
- `id` : identifiant de la fonctionnalité.
- `titre` : description de la fonctionnalité.

Un fichier JSON illisible ou un backlog sans fonctionnalité est refusé avec un message d'erreur.

### 2. Export final

À la fin de la partie, les joueurs peuvent télécharger un fichier JSON contenant les difficultés estimées et la règle utilisée.

Exemple : [export-final.json](exemples/export-final.json)

```json
{
  "projet": "Bibliothèque en ligne",
  "regle": "MEDIANE",
  "fonctionnalites": [
    {
      "id": "F1",
      "titre": "Rechercher un livre par titre",
      "difficulte": "5"
    },
    {
      "id": "F2",
      "titre": "Emprunter un livre disponible",
      "difficulte": "2"
    },
    {
      "id": "F3",
      "titre": "Recevoir un rappel avant la date de retour",
      "difficulte": "8"
    }
  ]
}
```

- `regle` : règle de validation choisie (`STRICTE` ou `MEDIANE`).
- `difficulte` : estimation validée pour chaque fonctionnalité.

La difficulté est enregistrée sous forme de chaîne de caractères pour conserver également la valeur `1/2`.

### 3. Sauvegarde café

Lorsque tous les joueurs choisissent la carte café, ils peuvent télécharger une sauvegarde de la partie.

Exemple : [sauvegarde-cafe.json](exemples/sauvegarde-cafe.json)

```json
{
  "joueurs": ["ANA", "bob"],
  "regle": "STRICTE",
  "numeroTour": 1,
  "indexFonctionnalite": 1,
  "backlog": {
    "projet": "Bibliothèque en ligne",
    "fonctionnalites": [
      {
        "id": "F1",
        "titre": "Rechercher un livre par titre",
        "difficulte": "13"
      },
      {
        "id": "F2",
        "titre": "Emprunter un livre disponible",
        "difficulte": null
      },
      {
        "id": "F3",
        "titre": "Recevoir un rappel avant la date de retour",
        "difficulte": null
      }
    ]
  }
}
```

- `joueurs` : liste des pseudos.
- `regle` : règle de validation utilisée.
- `numeroTour` : numéro du tour en cours.
- `indexFonctionnalite` : position de la fonctionnalité en cours, à partir de zéro.
- `backlog` : fonctionnalités et estimations déjà réalisées.
- `null` : fonctionnalité qui n'a pas encore été estimée.

Dans cet exemple, la première fonctionnalité a été estimée à 13 et la partie reprend à la deuxième fonctionnalité.

## Organisation du projet

| Dossier ou fichier | Contenu |
|---|---|
| `src/main/java/fr/lyon2/capi/capi/jeu/` | Logique du jeu et gestion des fichiers JSON |
| `src/main/java/fr/lyon2/capi/capi/web/` | Contrôleurs de l'application |
| `src/main/resources/templates/` | Pages HTML avec Thymeleaf |
| `src/main/resources/static/` | Fichiers CSS et JavaScript |
| `src/test/java/` | Tests automatisés |
| `exemples/` | Exemples de fichiers JSON |
| `rendus/` | Rendus des séances R0, R1 et R2 |
| `docs/` | ADR, rétrospectives et rapport final |
| `.github/workflows/ci.yml` | Configuration de l'intégration continue |
| `AI_LOG.md` | Journal d'utilisation de l'intelligence artificielle |
| `pom.xml` | Configuration Maven et dépendances |

## Intégration continue

Le projet utilise GitHub Actions pour automatiser certaines vérifications.

Le workflow est configuré pour se lancer :

- À chaque push sur la branche `main`.
- À chaque pull request vers la branche `main`.

Les étapes du workflow sont :

1. Récupération du code du dépôt.
2. Installation de Java 21.
3. Exécution des tests avec Maven.
4. Génération de la documentation JavaDoc.
5. Publication de la documentation sous forme d'artefact.

Le workflow est disponible dans :

[Configuration de la CI](.github/workflows/ci.yml)

Les exécutions sont accessibles dans :

[GitHub Actions](https://github.com/adja2002/PlaningPoker/actions)

## Documentation JavaDoc

### Génération en local

Sous Windows :

```powershell
.\mvnw.cmd javadoc:javadoc
```

Sous Linux ou macOS :

```bash
./mvnw javadoc:javadoc
```

La documentation HTML est générée dans le dossier `target/`.

### Récupération depuis GitHub Actions

1. Ouvrir l'onglet Actions du dépôt GitHub.
2. Sélectionner une exécution réussie du workflow CI.
3. Descendre jusqu'à la section Artifacts.
4. Télécharger l'artefact `javadoc`.
5. Décompresser le dossier.
6. Ouvrir le fichier `index.html` dans un navigateur.

## Documentation du projet

- [Rendu R0](rendus/R0.md)
- [Rendu R1](rendus/R1.md)
- [Rendu R2](rendus/R2.md)
- [Journal d'utilisation de l'IA](AI_LOG.md)

## Choix et limites

[À rédiger personnellement par le binôme en 5 à 10 lignes.]

## Auteurs

- Adja Fatoumata Ndao
- Moussa Diallo

Master 1 Informatique  
Université Lumière Lyon 2  
Année universitaire 2026-2027