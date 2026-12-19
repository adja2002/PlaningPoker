# AI_LOG.md : journal d'usage de l'IA

> À placer à la racine du dépôt. À remplir **au fil de l'eau**, pas en fin de projet. Une entrée par tâche (pas par message), en 5 lignes.
> Rappel : l'IA est autorisée pour le **code de production** et la **configuration d'outils** uniquement. Qui a fait la demande, les fichiers touchés et les commits se retrouvent dans l'historique Git : ne les recopiez pas.

## Outils utilisés (à remplir une fois)

| Outil | Modèle (si connu) | Mode (autocomplétion, chat, agent) |
|---|---|---|
| Claude (claude.ai) | Claude Opus 5.5 | Chat |
| ChatGPT (OpenAI) | Non précisé | Chat |

Fichier d'instructions pour agent versionné (`CLAUDE.md`, `AGENTS.md`...) : non

## Entrées

### 2026-11-05 : configuration du projet Spring Boot, hello world et premier test (configuration)

- **Demande (résumé fidèle)** : comment configurer le projet sur Spring Initializr (dépendances), écrire un hello world et un test JUnit 5, et les lancer avec Maven.
- **Résultat** : modifié.
- **Ce que nous avons vérifié** : `./mvnw test` (2 tests passés, BUILD SUCCESS) et `./mvnw spring-boot:run` (« Hello world » affiché).
- **Ce que nous avons changé ou rejeté, et pourquoi** : dépendances limitées à Spring Web et Thymeleaf (JPA et Security écartées : inutiles et bloquantes) ; hello world placé dans une méthode `message()` pour pouvoir la tester ; Java 21 retenu pour être compatible avec les deux machines.

### 2026-11-08 : saisie du nombre de joueurs et des pseudos (US-01)

- **Demande (résumé fidèle)** : code Spring Boot pour saisir le nombre de joueurs et leurs pseudos, en séparant la logique (package `jeu`) de l'interface (package `web`), avec un test JUnit.
- **Résultat** : modifié.
- **Ce que nous avons vérifié** : `./mvnw test` (tests passés) et essai manuel dans le navigateur avec 3 joueurs.
- **Ce que nous avons changé ou rejeté, et pourquoi** : `record` remplacé par une classe avec `getPseudo()` (lisibilité et compatibilité Thymeleaf) ; nom des paramètres ajouté dans `@RequestParam` et pages déplacées dans `templates/` (corrections d'une erreur 500).

### 2026-11-08 : chargement du backlog JSON et affichage de la première fonctionnalité (US-07)

- **Demande (résumé fidèle)** : code pour lire un backlog JSON (Jackson), le valider, et afficher la première fonctionnalité, avec la logique dans le package `jeu` et des tests JUnit.
- **Résultat** : modifié.
- **Ce que nous avons vérifié** : `./mvnw test` (tous les tests passés, dont JSON invalide et backlog vide) ; essai manuel avec `exemples/backlog.json` et avec un fichier vide (message d'erreur, pas de plantage).
- **Ce que nous avons changé ou rejeté, et pourquoi** : méthode de chargement déplacée de `CapiApplication` vers `PartieController` (mauvais fichier, erreurs de compilation).

### 2026-11-21 : workflow d'intégration continue GitHub Actions (configuration)

- **Demande (résumé fidèle)** : fichier GitHub Actions pour Java 21 et Maven, déclenché sur push et pull request vers main, qui lance `./mvnw test`.
- **Résultat** : modifié.
- **Ce que nous avons vérifié** : exécution de la CI sur la pull request, lecture de chaque ligne.
- **Ce que nous avons changé ou rejeté, et pourquoi** : commentaires du YAML écrits par nous ; ajout de `chmod +x mvnw`, nécessaire pour lancer Maven sous Linux.

### 2026-11-21 : vote caché puis révélation (US-02)

- **Demande (résumé fidèle)** : code pour que chaque joueur vote à tour de rôle sur le même écran, sans voir les votes des autres, puis révélation ; logique dans la classe `Tour` (package `jeu`) et tests JUnit.
- **Résultat** : modifié.
- **Ce que nous avons vérifié** : `./mvnw test` (11 tests passés) et essai manuel avec 2 joueurs (votes cachés, révélation, nouveau tour).
- **Ce que nous avons changé ou rejeté, et pourquoi** : `getPseudo()` remplacé par `pseudo()` (Joueur est un record) ; code collé par erreur dans de mauvais fichiers, corrigé ; 404 sur `/vote` corrigée en mettant à jour `PartieController`.

### 2026-11-22 : implémentation du moteur de règles (US-03, US-04, US-05)

- **Demande (résumé fidèle)** : aide à l'implémentation en Java du moteur de règles du Planning Poker, avec unanimité au premier tour, règle stricte et médiane à partir du deuxième tour.
- **Résultat** : modifié.
- **Ce que nous avons vérifié** : `./mvnw test` (19 tests réussis, BUILD SUCCESS) et exécution de la CI GitHub Actions.
- **Ce que nous avons changé ou rejeté, et pourquoi** : utilisation d'une liste triée pour calculer la médiane ; choix de la valeur centrale supérieure en cas de nombre pair de votes ; prise en compte de la carte `1/2`. La sauvegarde avec la carte café reste à implémenter.

### 2026-12-19 : ajout des commentaires JavaDoc

- **Demande (résumé fidèle)** : ajouter des commentaires JavaDoc simples en français pour expliquer les classes, les méthodes, les paramètres et les valeurs retournées.
- **Résultat** : commentaires ajoutés aux neuf classes Java.
- **Ce que nous avons vérifié** : `.\mvnw.cmd clean test` (19 tests réussis) et `.\mvnw.cmd javadoc:javadoc` (BUILD SUCCESS avec 13 avertissements).
- **Ce que nous avons changé ou rejeté, et pourquoi** : [à compléter selon les corrections réellement apportées aux propositions].

### 2026-12-19 : génération automatique de la JavaDoc avec GitHub Actions (configuration)

- **Demande (résumé fidèle)** : ajouter la génération automatique de la JavaDoc dans la CI et permettre son téléchargement depuis GitHub Actions.
- **Résultat** : modifié.
- **Ce que nous avons vérifié** : lecture des modifications du workflow avec `git diff`. La génération sur GitHub Actions reste à vérifier.
- **Ce que nous avons changé ou rejeté, et pourquoi** : première proposition modifiée pour conserver les anciens commentaires et les étapes existantes du workflow. Seules les étapes de génération et de publication de la JavaDoc ont été ajoutées.

### 2026-12-19 : intégration du moteur de règles (US-03, US-04, US-05)

- **Demande (résumé fidèle)** : intégrer le moteur de règles au contrôleur, permettre le choix de la règle stricte ou médiane et afficher le résultat des votes.
- **Résultat** : intégration du moteur de règles dans l'application.
- **Ce que nous avons vérifié** : essai manuel dans le navigateur avec trois joueurs en mode strict. Au deuxième tour, les trois joueurs ont choisi la carte 2 et l'estimation a été validée à 2.
- **Ce que nous avons changé ou rejeté, et pourquoi** : [à compléter selon les modifications réellement apportées aux propositions].

## Bilan (à compléter en séance 4, 3 lignes)

- Nombre d'entrées et de propositions rejetées ou corrigées :
- Tâches où l'IA a fait gagner du temps :
- Tâches où l'IA a fait perdre du temps :

### 2026-12-19 : progression du backlog et gestion de la fin de partie (US-06)

- **Demande (résumé fidèle)** :
- **Résultat** :
- **Ce que nous avons vérifié** :
- **Ce que nous avons changé ou rejeté, et pourquoi** :

### 2026-12-19 : export des estimations au format JSON (US-06)

- **Demande (résumé fidèle)** :
- **Résultat** :
- **Ce que nous avons vérifié** :
- **Ce que nous avons changé ou rejeté, et pourquoi** :
### 2026-12-19 : sauvegarde de la partie avec la carte café (US-08)

- **Demande (résumé fidèle)** : détecter lorsque tous les joueurs choisissent la carte café et permettre la sauvegarde de la partie au format JSON.
- **Résultat** : fonctionnalité intégrée.
- **Ce que nous avons vérifié** : les 19 tests existants sont passés. Essai manuel avec deux joueurs, téléchargement du fichier JSON et vérification de la conservation des joueurs, de la règle et de la première estimation.
- **Ce que nous avons changé ou rejeté, et pourquoi** : [indiquer les modifications réellement apportées ou préciser si aucune proposition n'a été rejetée].

### 2026-12-19 : reprise d'une partie sauvegardée (US-09)

- **Demande (résumé fidèle)** : permettre aux joueurs de reprendre une partie à partir d'un fichier de sauvegarde JSON depuis le menu principal.
- **Résultat** : fonctionnalité intégrée.
- **Ce que nous avons vérifié** : chargement du fichier de sauvegarde et reprise de la partie avec les informations précédemment enregistrées.
- **Ce que nous avons changé ou rejeté, et pourquoi** : [préciser les éventuelles modifications apportées ou indiquer qu'aucune proposition n'a été rejetée].