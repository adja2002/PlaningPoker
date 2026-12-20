# AI_LOG.md — Journal d'utilisation de l'IA

## Outils utilisés

| Outil | Modèle | Mode |
|---|---|---|
| Claude (claude.ai) | Claude Opus 5.5 | Chat |
| ChatGPT (OpenAI) | Non précisé | Chat |

Fichier d'instructions pour agent versionné (`CLAUDE.md`, `AGENTS.md`...) : non.

## Entrées

### Premières séances — Choix du langage

- **Demande** : obtenir un avis supplémentaire pour comparer Python et Java.
- **Résultat** : choix de Java avec Spring Boot.
- **Ce que nous avons vérifié** : comparaison des possibilités offertes par les deux langages pour développer notre application.
- **Ce que nous avons changé ou rejeté, et pourquoi** : après discussion, nous avons retenu Java pour les tests unitaires et la possibilité de créer facilement le projet avec Spring Initializr. Nous n'avons pas conservé le détail de la recommandation de l'IA.

### 2026-11-05 — Configuration du projet Spring Boot

- **Demande** : configurer le projet avec Spring Initializr, créer un Hello World et un premier test JUnit.
- **Résultat** : modifié.
- **Ce que nous avons vérifié** : `./mvnw test` avec 2 tests réussis et lancement de l'application avec `./mvnw spring-boot:run`.
- **Ce que nous avons changé ou rejeté, et pourquoi** : nous avons conservé Spring Web et Thymeleaf et écarté JPA et Security qui étaient inutiles pour notre projet. Nous avons également choisi Java 21.

### 2026-11-08 — Saisie des joueurs (US-01)

- **Demande** : permettre la saisie du nombre de joueurs et de leurs pseudos avec Spring Boot, en séparant la logique du jeu et l'interface, avec un test JUnit.
- **Résultat** : modifié.
- **Ce que nous avons vérifié** : exécution des tests et essai manuel avec trois joueurs dans le navigateur.
- **Ce que nous avons changé ou rejeté, et pourquoi** : modification de la représentation des joueurs, ajout des noms des paramètres dans `@RequestParam` et déplacement des pages HTML dans `templates/` pour corriger une erreur 500.

### 2026-11-08 — Chargement du backlog JSON (US-07)

- **Demande** : lire un fichier JSON avec Jackson, vérifier son contenu et afficher la première fonctionnalité, avec des tests JUnit.
- **Résultat** : modifié.
- **Ce que nous avons vérifié** : exécution des tests avec un fichier valide, un JSON invalide et un backlog vide. Essai manuel avec `exemples/backlog.json`.
- **Ce que nous avons changé ou rejeté, et pourquoi** : déplacement de la méthode de chargement de `CapiApplication` vers `PartieController` pour corriger les erreurs de compilation et mieux organiser le code.

### 2026-11-21 — Configuration de GitHub Actions

- **Demande** : configurer un workflow GitHub Actions pour Java 21 et Maven afin de lancer automatiquement les tests.
- **Résultat** : modifié.
- **Ce que nous avons vérifié** : lecture du workflow et exécution de la CI sur une pull request.
- **Ce que nous avons changé ou rejeté, et pourquoi** : adaptation des commentaires et ajout initial de `chmod +x mvnw` pour permettre l'exécution du Maven Wrapper sous Linux. Le workflow a ensuite été adapté pour utiliser Maven directement.

### 2026-11-21 — Vote caché et révélation (US-02)

- **Demande** : permettre aux joueurs de voter chacun leur tour sur le même appareil sans voir les votes précédents, puis révéler les cartes, avec des tests JUnit.
- **Résultat** : modifié.
- **Ce que nous avons vérifié** : 11 tests réussis et essai manuel avec deux joueurs.
- **Ce que nous avons changé ou rejeté, et pourquoi** : remplacement de `getPseudo()` par `pseudo()` car Joueur est un record. Correction du mauvais emplacement de certains fichiers et d'une erreur 404 sur `/vote`.

### 2026-11-22 — Moteur de règles (US-03, US-04, US-05)

- **Demande** : implémenter les règles de validation avec l'unanimité au premier tour, la règle stricte et la médiane.
- **Résultat** : modifié.
- **Ce que nous avons vérifié** : 19 tests réussis avec Maven et exécution de la CI.
- **Ce que nous avons changé ou rejeté, et pourquoi** : utilisation d'une liste triée pour calculer la médiane, choix de la valeur centrale supérieure en cas de nombre pair de votes et prise en compte de la carte `1/2`.

### 2026-12-19 — Ajout de la JavaDoc

- **Demande** : ajouter des commentaires simples en français pour expliquer les classes, les méthodes, les paramètres et les valeurs retournées.
- **Résultat** : commentaires ajoutés aux neuf classes Java existantes à cette étape.
- **Ce que nous avons vérifié** : 19 tests réussis et génération locale de la JavaDoc avec `.\mvnw.cmd javadoc:javadoc`, avec 13 avertissements.
- **Ce que nous avons changé ou rejeté, et pourquoi** : nous avons demandé des explications plus simples et complété certaines descriptions de méthodes.

### 2026-12-19 — Génération automatique de la JavaDoc

- **Demande** : automatiser la génération de la JavaDoc et permettre son téléchargement depuis GitHub Actions.
- **Résultat** : modifié.
- **Ce que nous avons vérifié** : lecture des modifications avec `git diff` et génération de la documentation en local.
- **Ce que nous avons changé ou rejeté, et pourquoi** : la première proposition modifiait les anciens commentaires du workflow. Nous avons demandé de les conserver et d'ajouter uniquement les étapes nécessaires à la génération et à la publication de la JavaDoc.

### 2026-12-19 — Intégration du moteur de règles (US-03, US-04, US-05)

- **Demande** : intégrer le moteur de règles au contrôleur et permettre le choix entre la règle stricte et la médiane.
- **Résultat** : fonctionnalité intégrée.
- **Ce que nous avons vérifié** : essai manuel avec trois joueurs en mode strict. Au deuxième tour, les trois joueurs ont choisi la carte 2 et l'estimation a été validée à 2.
- **Ce que nous avons changé ou rejeté, et pourquoi** : conservation du moteur de règles existant et mémorisation de la règle et du numéro du tour dans la partie.

### 2026-12-19 — Progression du backlog (US-06)

- **Demande** : permettre le passage à la fonctionnalité suivante et afficher un bilan à la fin de la partie.
- **Résultat** : fonctionnalité intégrée.
- **Ce que nous avons vérifié** : 19 tests réussis et passage à la deuxième fonctionnalité après validation de la première.
- **Ce que nous avons changé ou rejeté, et pourquoi** : remplacement de l'utilisation systématique de la première fonctionnalité par un index permettant de parcourir le backlog. Le numéro du tour revient à 1 pour chaque nouvelle fonctionnalité.

### 2026-12-19 — Export des estimations (US-06)

- **Demande** : générer un fichier JSON contenant les fonctionnalités, les difficultés estimées et la règle choisie.
- **Résultat** : fonctionnalité intégrée.
- **Ce que nous avons vérifié** : exécution des tests existants, téléchargement du fichier JSON et ajout d'un exemple dans `exemples/export-final.json`.
- **Ce que nous avons changé ou rejeté, et pourquoi** : utilisation d'un contrôleur séparé pour le téléchargement afin de ne pas surcharger le contrôleur principal.

### 2026-12-19 — Sauvegarde avec la carte café (US-08)

- **Demande** : détecter lorsque tous les joueurs choisissent la carte café et permettre la sauvegarde de la partie.
- **Résultat** : fonctionnalité intégrée.
- **Ce que nous avons vérifié** : 19 tests existants réussis et essai manuel avec deux joueurs. Lors du premier essai, la première fonctionnalité avait une difficulté de 13 et la partie était interrompue sur la deuxième fonctionnalité.
- **Ce que nous avons changé ou rejeté, et pourquoi** : ajout d'une vérification de l'unanimité café pour distinguer une pause d'un simple désaccord. Les votes café ne sont pas conservés pour éviter de redéclencher la pause à la reprise.

### 2026-12-19 — Reprise d'une partie (US-09)

- **Demande** : permettre la reprise d'une partie à partir d'une sauvegarde JSON depuis le menu principal.
- **Résultat** : fonctionnalité intégrée.
- **Ce que nous avons vérifié** : chargement du fichier de sauvegarde depuis le menu principal et reprise de la partie.
- **Ce que nous avons changé ou rejeté, et pourquoi** : séparation du chargement d'un backlog et de celui d'une sauvegarde car les deux fichiers ont des structures différentes.

### 2026-12-19 — Historique des votes (US-10)

- **Demande** : conserver les informations des anciens tours de vote pour suivre l'évolution des estimations.
- **Résultat** : création de la structure `HistoriqueTour`.
- **Ce que nous avons vérifié** : présence du numéro du tour, des votes, de la fonctionnalité concernée, de la valeur retenue et de l'indication de la pause café. L'affichage complet reste à vérifier.
- **Ce que nous avons changé ou rejeté, et pourquoi** : utilisation de `List.copyOf()` pour conserver une copie des votes et éviter de modifier les anciens résultats.

### 2026-12-19 — Amélioration de l'interface graphique

- **Demande** : améliorer les pages avec du HTML et du CSS, ajouter des cartes de vote interactives, une barre de progression et une mascotte animée.
- **Résultat** : partiellement fonctionnel.
- **Ce que nous avons vérifié** : affichage de la page d'accueil, des formulaires et des cartes de vote dans le navigateur.
- **Ce que nous avons changé ou rejeté, et pourquoi** : correction de l'emplacement des dossiers CSS et JavaScript. Le changement d'expression de la mascotte au survol des cartes reste à corriger.

### 2026-12-20 — Rétrospective du projet

- **Demande** : organiser nos notes sur les séances, la programmation en binôme et le travail à distance.
- **Résultat** : ChatGPT a proposé une rédaction des deux parties de la rétrospective.
- **Ce que nous avons vérifié** : les informations sur notre organisation ont été fournies à partir de notre expérience du projet.
- **Limite** : les durées réelles de développement de chaque user story restent à confirmer.

### 2026-12-20 — Mise à jour du README et du journal IA

- **Demande** : relire et compléter les documents à partir des informations du projet.
- **Résultat** : préparation des deux fichiers Markdown et mise à jour du bilan.
- **Ce que nous avons vérifié** : comparaison avec les informations du projet, les commandes Maven et les exemples JSON.
- **Ce que nous avons changé ou rejeté, et pourquoi** : mise à jour de la difficulté de la première fonctionnalité dans l'exemple de sauvegarde du README pour correspondre au dernier fichier enregistré.

## Bilan

- **Nombre d'entrées** : 18 entrées, dont 7 indiquées comme modifiées. Ce nombre correspond aux tâches et ne permet pas de compter séparément toutes les propositions corrigées ou rejetées.
- **Tâches où l'IA nous a fait gagner du temps** : développement des fonctionnalités Java, gestion des fichiers JSON, configuration de la CI, JavaDoc et création des interfaces graphiques.
- **Tâches où l'IA nous a fait perdre du temps** : correction des erreurs d'intégration, problèmes liés aux chemins des fichiers CSS et JavaScript et fonctionnement de la mascotte.