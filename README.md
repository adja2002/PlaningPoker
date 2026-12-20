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

Cloner le dépôt.

```bash
git clone https://github.com/adja2002/PlaningPoker.git
```

Se placer dans le dossier du projet.

```bash
cd PlaningPoker
```

Vérifier la version de Java.

```bash
java -version
javac -version
```

Si la variable `JAVA_HOME` est définie, elle doit pointer vers le dossier du JDK.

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

Une fois l'application démarrée, ouvrir le navigateur à l'adresse suivante.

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

Les rapports de tests sont disponibles dans le dossier `target/surefire-reports/`.

## Fonctionnalités

### Fonctionnalités obligatoires

- Choisir le nombre de joueurs.
- Saisir les pseudos des joueurs.
- Choisir une règle de validation.
- Charger un backlog au format JSON.
- Voter à tour de rôle sans voir les votes des autres joueurs.
- Révéler les votes lorsque tous les joueurs ont voté.
- Vérifier l'unanimité au premier tour.
- Recommencer un tour en cas de désaccord.
- Passer à la fonctionnalité suivante après validation.
- Sauvegarder une partie avec la carte café.
- Reprendre une partie sauvegardée.
- Afficher le bilan des estimations.
- Télécharger les résultats au format JSON.

### Fonctionnalité bonus

- Historique des tours de vote (US-10).

La structure `HistoriqueTour` permet de conserver les informations
des anciens tours. L'affichage complet de l'historique reste à vérifier.

### Interface graphique

- Cartes de vote interactives.
- Barre de progression du backlog.
- Affichage du numéro du tour.
- Affichage de la règle choisie.
- Affichage des résultats des votes.

## Utilisation

### Commencer une nouvelle partie

1. Ouvrir http://localhost:8080.
2. Choisir le nombre de joueurs.
3. Saisir le pseudo de chaque joueur.
4. Choisir la règle de validation.
5. Charger un fichier backlog au format JSON.
6. Commencer le vote.
7. Chaque joueur choisit une carte à son tour.
8. Les votes sont révélés lorsque tous les joueurs ont voté.
9. Si l'estimation est validée, passer à la fonctionnalité suivante.
10. Une fois toutes les fonctionnalités estimées, télécharger les résultats.

### Faire une pause café

1. Tous les joueurs choisissent la carte café.
2. Les votes sont révélés.
3. Télécharger le fichier de sauvegarde JSON.
4. Conserver le fichier pour reprendre la partie plus tard.

### Reprendre une partie

1. Ouvrir la page d'accueil.
2. Aller dans la section « Reprendre une partie ».
3. Sélectionner le fichier de sauvegarde JSON.
4. Cliquer sur le bouton permettant de reprendre la partie.

La partie reprend avec les mêmes joueurs, la même règle,
les estimations précédentes et la fonctionnalité en cours.

## Règles de validation

La règle est choisie depuis le menu de configuration
avant le chargement du backlog.

### Règle stricte

Tous les joueurs doivent choisir la même valeur pour valider
une estimation, quel que soit le numéro du tour.

| Votes | Résultat |
|---|---|
| 5, 5, 5 | Estimation validée à 5 |
| 3, 5, 8 | Nouveau tour |
| 8, 8, 8 | Estimation validée à 8 |

### Règle médiane

Au premier tour de chaque fonctionnalité, l'unanimité est obligatoire.

À partir du deuxième tour, les votes numériques sont triés
dans l'ordre croissant et la valeur centrale est retenue.

Lorsque le nombre de votes est pair, la plus grande des deux
valeurs centrales est retenue.

| Tour | Votes | Résultat |
|---|---|---|
| 1 | 5, 5, 5 | Estimation validée à 5 |
| 1 | 3, 5, 8 | Nouveau tour |
| 2 | 3, 5, 8 | Estimation validée à 5 |
| 2 | 3, 5, 8, 13 | Estimation validée à 8 |
| 2 | 3, 8, 8, 13 | Estimation validée à 8 |

Le numéro du tour revient à 1 pour chaque nouvelle fonctionnalité.

## Cartes disponibles

Les cartes utilisées dans l'application sont les suivantes.

`0`, `1/2`, `1`, `2`, `3`, `5`, `8`, `13`, `20`, `40`, `100`, `?`, `café`.

### Cartes spéciales

| Carte | Comportement |
|---|---|
| `1/2` | Correspond à une difficulté de 0,5 |
| `?` | Demande de précisions et nouveau tour |
| `café` pour certains joueurs | Nouveau tour |
| `café` pour tous les joueurs | Sauvegarde de la partie |

## Format des fichiers JSON

Les fichiers d'exemple sont disponibles dans le dossier
[exemples](exemples/).

### 1. Backlog

Le backlog contient le nom du projet et la liste des fonctionnalités à estimer.

Exemple disponible dans [backlog.json](exemples/backlog.json).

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

| Champ | Description |
|---|---|
| `projet` | Nom du projet |
| `fonctionnalites` | Liste des fonctionnalités |
| `id` | Identifiant de la fonctionnalité |
| `titre` | Description de la fonctionnalité |

Un fichier JSON illisible ou un backlog sans fonctionnalité
est refusé avec un message d'erreur.

### 2. Export final

À la fin de la partie, les joueurs peuvent télécharger un fichier
JSON contenant les difficultés estimées et la règle utilisée.

Exemple disponible dans [export-final.json](exemples/export-final.json).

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

| Champ | Description |
|---|---|
| `regle` | Règle choisie, STRICTE ou MEDIANE |
| `difficulte` | Estimation validée pour chaque fonctionnalité |

La difficulté est enregistrée sous forme de chaîne de caractères
pour conserver également la valeur `1/2`.

### 3. Sauvegarde café

Lorsque tous les joueurs choisissent la carte café,
ils peuvent télécharger une sauvegarde de la partie.

Exemple disponible dans [sauvegarde-cafe.json](exemples/sauvegarde-cafe.json).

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
        "difficulte": "40"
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

| Champ | Description |
|---|---|
| `joueurs` | Liste des pseudos |
| `regle` | Règle de validation utilisée |
| `numeroTour` | Numéro du tour en cours |
| `indexFonctionnalite` | Position de la fonctionnalité en cours, à partir de zéro |
| `backlog` | Fonctionnalités et estimations déjà réalisées |
| `difficulte` à `null` | Fonctionnalité qui n'a pas encore été estimée |

Dans cet exemple, la première fonctionnalité a été estimée à 40
et la partie reprend à la deuxième fonctionnalité.

## Organisation du projet

| Dossier ou fichier | Contenu |
|---|---|
| `src/main/java/fr/lyon2/capi/capi/jeu/` | Logique du jeu et gestion des fichiers JSON |
| `src/main/java/fr/lyon2/capi/capi/web/` | Contrôleurs de l'application |
| `src/main/resources/templates/` | Pages HTML avec Thymeleaf |
| `src/main/resources/static/css/` | Feuilles de style CSS |
| `src/main/resources/static/js/` | Fichiers JavaScript |
| `src/test/java/` | Tests automatisés |
| `exemples/` | Exemples de fichiers JSON |
| `rendus/` | Rendus R0, R1 et R2 |
| `docs/` | ADR, rétrospectives et rapport final |
| `.github/workflows/ci.yml` | Configuration de l'intégration continue |
| `AI_LOG.md` | Journal d'utilisation de l'IA |
| `pom.xml` | Configuration Maven et dépendances |

## Intégration continue

Le projet utilise GitHub Actions pour automatiser
l'exécution des tests et la génération de la documentation.

Le workflow est déclenché dans les deux situations suivantes.

- À chaque push sur la branche `main`.
- À chaque pull request vers la branche `main`.

### Étapes du workflow

1. Récupération du code du dépôt.
2. Installation de Java 21.
3. Exécution des tests avec Maven.
4. Génération de la JavaDoc.
5. Publication de la documentation sous forme d'artefact.

### Liens

- [Configuration de la CI](.github/workflows/ci.yml)
- [Exécutions GitHub Actions](https://github.com/adja2002/PlaningPoker/actions)

## Documentation JavaDoc

La documentation du code est générée avec JavaDoc.

### Génération en local

Sous Windows avec PowerShell.

```powershell
.\mvnw.cmd javadoc:javadoc
```

Sous Linux ou macOS.

```bash
./mvnw javadoc:javadoc
```

La documentation HTML est générée dans le dossier `target/`.

Selon le dossier créé par Maven, ouvrir l'un des fichiers suivants.

- `target/reports/apidocs/index.html`
- `target/site/apidocs/index.html`

### Récupération depuis GitHub Actions

1. Ouvrir l'onglet Actions du dépôt GitHub.
2. Sélectionner une exécution réussie du workflow CI.
3. Descendre jusqu'à la section Artifacts.
4. Télécharger l'artefact `javadoc`.
5. Décompresser le dossier téléchargé.
6. Ouvrir le fichier `index.html` dans un navigateur.

## Documentation du projet

### Rendus des séances

- [R0 — Cas d'utilisation et user stories](rendus/R0.md)
- [R1 — Sprint 0 et Planning Poker](rendus/R1.md)
- [R2 — Tests et intégration continue](rendus/R2.md)

### Décisions de conception

- [ADR-01 — Choix du langage et organisation du code](docs/adr/ADR-01.md)
- [ADR-02 — Décisions sur les règles de validation](docs/adr/ADR-02.md)

### Autres documents

- [Rétrospectives du projet](docs/retrospectives.md)
- [Rapport final](docs/rapport.pdf)
- [Journal d'utilisation de l'IA](AI_LOG.md)

## Choix et limites

## Choix et limites

Pour ce projet, nous avons choisi de développer une application web de Planning Poker afin de faciliter l’estimation des User Stories lors des réunions agiles. L’utilisation de Java et Spring Boot nous a permis de structurer l’application et de séparer la logique métier de la partie web. Nous avons également retenu le format JSON pour la gestion et l’export des données, ce qui facilite leur réutilisation. Les règles d’estimation, notamment le calcul de la médiane et la gestion des estimations, ont été testées avec des tests unitaires. Cependant, l’application reste limitée à une utilisation simple et ne propose pas encore toutes les fonctionnalités d’un outil collaboratif complet. Certaines évolutions, comme l’amélioration de l’historique des sessions et l’automatisation de tests de bout en bout, pourraient être ajoutées par la suite. Ce projet nous a permis de mettre en pratique les principes de développement, de tests et de travail en équipe.

## Auteurs

- Adja Fatoumata Ndao
- Thierno Moussa Diallo

Master 1 Informatique  
Université Lumière Lyon 2  
Année universitaire 2026-2027