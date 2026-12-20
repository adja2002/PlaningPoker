# Rétrospectives du projet CAPI – Planning Poker

- **Binôme** : B3-6
- **Membres** : Adja Fatoumata Ndao et Thierno Moussa Diallo
- **Formation** : Master 1 Informatique – Université Lumière Lyon 2

## Partie A – Rétrospective de la séance 3

### 1. Ce qui a bien fonctionné

Pour les deux premières séances, nous nous retrouvions à la bibliothèque
pour travailler ensemble. Avant de commencer à coder, nous prenions le
temps de discuter des technologies à utiliser et de nous expliquer
les concepts que nous n'avions pas bien compris.

Nous avons utilisé la programmation en binôme avec des sessions de
25 à 30 minutes. Au début, Adja était pilote et Moussa copilote.
Le pilote écrivait le code pendant que le copilote observait
l'ensemble et proposait des améliorations. Ensuite, nous inversions
les rôles.

Nous n'étions pas toujours d'accord sur les choix techniques.
Par exemple, Moussa voulait utiliser Python car il trouvait ce langage
plus simple pour développer rapidement l'application. Adja préférait
Java pour les tests unitaires et la possibilité d'utiliser Spring Boot,
Thymeleaf et Spring Initializr pour créer le projet et gérer les
dépendances.

Chacun expliquait son choix et nous discutions avant de prendre
une décision. Lorsque nous avions du mal à nous mettre d'accord,
nous demandions parfois un avis supplémentaire à l'IA.

Nous avons également apprécié plusieurs pratiques.

- Le découpage du cas d'utilisation CU-01 en user stories nous
  a permis de mieux organiser notre travail.
- Le découpage de l'US-01 pour créer l'US-07 et celui de l'US-06
  pour créer les US-08 et US-09 nous ont permis de mieux répartir
  les fonctionnalités.
- La rédaction des critères d'acceptation avant le développement
  nous a aidés à comprendre les règles du jeu.
- Le walking skeleton nous a permis d'obtenir rapidement une
  première version fonctionnelle avec la saisie des joueurs
  et le chargement du backlog.
- La séparation entre les packages `jeu` et `web` nous a permis
  de tester la logique du jeu indépendamment de l'interface.
- L'intégration continue avec GitHub Actions nous a permis
  d'automatiser l'exécution des tests.

### 2. Ce qui a posé problème

Au début du projet, nous avons rencontré des difficultés avec Git.
Le code de l'US-01 a été envoyé directement sur la branche `main`
car nous avions oublié de créer une branche avant de commencer.

Nous avons également rencontré plusieurs problèmes techniques.

- Une erreur 500 liée au mauvais emplacement des fichiers HTML
  lors du développement de l'US-01.
- Une erreur 404 liée à la configuration du contrôleur
  lors du développement du vote caché (US-02).
- Des erreurs de compilation causées par du code placé dans
  les mauvais fichiers.
- Des difficultés avec la configuration de `JAVA_HOME`.
- Des difficultés avec Git, notamment lors des changements
  de branches et des opérations de fusion.

Pour les deux dernières séances, nous avons davantage travaillé
à distance, notamment à cause des grèves et de nos disponibilités.

Il était parfois difficile de trouver un créneau commun pour
programmer ensemble ou relire les pull requests. Nous avons donc
dû avancer individuellement sur certaines tâches.

### 3. Les améliorations décidées

À la suite de ces difficultés, nous avons décidé de prendre
plusieurs habitudes.

- Créer une branche avant de commencer une nouvelle fonctionnalité.
- Vérifier la branche utilisée avec `git branch`.
- Vérifier les modifications avec `git status` et `git diff`.
- Faire des commits réguliers avec des messages explicites.
- Utiliser les pull requests pour faciliter les relectures.
- Vérifier les fichiers avant de modifier le code.
- Relire et comprendre les propositions de l'IA.
- Exécuter régulièrement les tests avec Maven.

### 4. Suivi des améliorations

Nous avons appliqué plusieurs de ces améliorations pendant
la suite du projet.

Nous avons notamment créé des branches différentes pour les
fonctionnalités suivantes.

| Branche | Travail réalisé |
|---|---|
| `feature/moteur-regles` | Développement du moteur de règles |
| `feature/integration-regles` | Intégration des règles dans l'application |
| `feature/progression-backlog` | Progression du backlog et export JSON |
| `feature/sauvegarde-cafe` | Sauvegarde de la partie |
| `feature/reprise-partie` | Reprise d'une partie sauvegardée |
| `feature/historique-votes` | Historique des tours de vote |
| `feature/interface-css` | Amélioration de l'interface graphique |

Nous avons également réalisé plusieurs commits pour une même
fonctionnalité afin de mieux suivre son évolution.

Par exemple, pour la sauvegarde café (US-08), nous avons séparé
la détection du vote café unanime, la création du fichier JSON
et la gestion de son téléchargement.

L'utilisation des pull requests nous a permis de garder une trace
des modifications et de faciliter le travail à distance.

Cependant, la programmation en binôme est restée plus difficile
à organiser pendant les dernières séances.

---

## Partie B – Rétrospective finale de la séance 4

### 1. Estimation et réalité

Lors de la première séance, nous avons utilisé le Planning Poker
pour estimer la difficulté de nos user stories.

Avec le développement, nous avons constaté que certaines
fonctionnalités demandaient plus de temps que prévu.

Les estimations initiales sont disponibles dans notre [rendu R1](../rendus/R1.md).

| User story | Estimation initiale | Temps réel | Difficultés rencontrées |
|---|---|---|---|
| US-01 – Saisie des joueurs | 3 points | environ 2h | Erreur 500 et gestion des branches Git |
| US-07 – Chargement du backlog JSON | 8 points | environ 1h | Lecture du JSON et gestion des fichiers invalides |
| US-02 – Vote caché | 8 points | environ 3h | Gestion des votes, erreur 404 et mauvais emplacement des fichiers |

Au début, nous avons surtout pris en compte la difficulté du code
dans nos estimations. Nous n'avions pas suffisamment pensé au temps
nécessaire pour configurer les outils, comprendre les erreurs et
corriger les problèmes techniques.

Par exemple, l'US-01 nous semblait relativement simple puisqu'il
fallait principalement saisir le nombre de joueurs et leurs pseudos.
Cependant, les problèmes de configuration et l'erreur 500 nous ont
fait perdre du temps.

Pour l'US-07, il fallait également prendre en compte les fichiers
JSON invalides et les backlogs vides.

Pour l'US-02, nous devions gérer l'ordre des joueurs et nous assurer
que les votes restaient cachés jusqu'à la fin du tour.

Nous avons compris qu'une fonctionnalité estimée avec peu de points
pouvait quand même prendre beaucoup de temps.

Nous avons aussi compris que les points du Planning Poker représentent
une difficulté relative et qu'ils ne correspondent pas directement
à un nombre d'heures.

Pour un prochain projet, nous prendrons davantage en compte les
difficultés techniques, les cas particuliers et notre niveau de
connaissance des outils.

### 2. Retour sur les pratiques utilisées

#### La pratique qui nous a le plus aidés : la programmation en binôme

La programmation en binôme nous a été particulièrement utile
pendant les premières séances.

Pendant que l'un écrivait le code, l'autre pouvait prendre du recul,
repérer certaines erreurs et proposer d'autres solutions.

Le changement régulier des rôles nous permettait également de
participer tous les deux au développement et de mieux comprendre
le fonctionnement de l'application.

Lorsque nous n'étions pas d'accord, chacun devait expliquer son
raisonnement et justifier sa proposition.

Cette pratique était plus facile à appliquer lorsque nous étions
ensemble à la bibliothèque.

#### Les tests d'abord

Le fait de réfléchir aux tests avant de développer nous a aidés
à mieux comprendre les résultats attendus.

Cela a été particulièrement utile pour les règles de validation,
comme l'unanimité au premier tour, la règle stricte et le calcul
de la médiane.

Par exemple, pour les votes 3, 5, 8 et 13 au deuxième tour avec
la règle médiane, nous avons décidé de retenir la valeur 8.
Ce cas correspond au critère d'acceptation CA-05.2 et à la ligne 8
de notre table de décision.

Nous avons également expérimenté la démarche TDD en écrivant
les tests du moteur de règles avant son implémentation.

Les éléments suivants permettent de retrouver cette démarche.

- [Table de décision R2](../rendus/R2.md)
- [Commit rouge avec les tests avant l'implémentation](https://github.com/adja2002/PlaningPoker/commit/a692dacab7488dc21fb7fb4a87721ff7dc50623f)
- [Exécution rouge de la CI](https://github.com/adja2002/PlaningPoker/actions/runs/45041085819)
- [Exécution verte de la CI](https://github.com/adja2002/PlaningPoker/actions/runs/45044035881)

#### L'intégration continue

L'intégration continue avec GitHub Actions nous a permis
d'automatiser l'exécution des tests lors des pull requests vers
`main` et des push sur `main`.

Nous avons également ajouté la génération automatique de la JavaDoc.

Cette pratique nous a permis de vérifier plus facilement que
les modifications apportées ne cassaient pas les fonctionnalités
déjà couvertes par les tests.

Cependant, nous avons compris que la réussite des tests ne garantit
pas que toutes les fonctionnalités de l'application fonctionnent
correctement. Il faut également réaliser des essais dans le navigateur.

#### La pratique qui nous a le plus gênés : la revue croisée

La revue croisée a parfois été difficile à organiser,
principalement à cause de nos disponibilités.

Lors du travail à distance, il fallait parfois attendre que
l'autre membre du binôme soit disponible pour relire les
modifications et fusionner les pull requests.

Malgré cette difficulté, la revue croisée nous a permis de suivre
les modifications apportées par l'autre membre du binôme.

Pour un prochain projet, nous prévoirons dès le départ des
créneaux communs pour le développement et les relectures.

### 3. Utilisation de l'intelligence artificielle

Pendant le projet, nous avons utilisé Claude et ChatGPT.

Nous avons principalement utilisé ces outils pour nous aider
dans le développement de l'application, la configuration des outils
et la compréhension des erreurs rencontrées.

#### Les tâches sur lesquelles l'IA nous a fait gagner du temps

- La configuration du projet Spring Boot.
- La compréhension de certaines erreurs techniques.
- La gestion des fichiers JSON.
- L'implémentation du moteur de règles.
- La configuration de GitHub Actions.
- La génération de la JavaDoc.
- La sauvegarde et la reprise d'une partie.
- L'amélioration de l'interface graphique avec le CSS.

#### Les tâches sur lesquelles l'IA nous a fait perdre du temps

Certaines propositions ne correspondaient pas exactement
à l'organisation de notre projet.

Par exemple, l'utilisation de `getPseudo()` ne correspondait
pas à notre record `Joueur`. Nous avons dû utiliser la méthode
`pseudo()`.

Nous avons également dû corriger certaines propositions concernant
l'emplacement du code et la configuration des contrôleurs.

Lors de la modification du workflow GitHub Actions, nous avons
demandé de conserver les commentaires et les étapes déjà présents
dans notre fichier.

Enfin, nous avons essayé d'ajouter une mascotte capable de changer
d'expression selon les cartes choisies. Cette partie n'a pas
fonctionné comme prévu malgré plusieurs essais.

Nous avons donc préféré donner la priorité aux fonctionnalités
obligatoires de l'application.

#### Bilan des propositions de l'IA

Dans la dernière version de notre [AI_LOG.md](../AI_LOG.md),
nous avons recensé 18 entrées, dont 7 indiquées comme modifiées.

Ce nombre correspond aux entrées identifiées comme modifiées.
Certaines entrées regroupent plusieurs corrections.

Ces expériences nous ont permis de comprendre que les propositions
de l'IA doivent être adaptées au contexte de notre application.

Nous avons appris qu'il est important de relire le code proposé,
de comprendre son fonctionnement et de le tester avant de l'intégrer.

Nous avons également utilisé ChatGPT pour nous aider à organiser
et à reformuler nos notes de rétrospective.

### 4. Ce que nous ferions différemment

Si nous devions recommencer ce projet, nous essaierions de prendre
les habitudes suivantes.

- Mieux organiser nos disponibilités dès le début.
- Prévoir davantage de temps pour la configuration des outils.
- Travailler plus régulièrement en binôme.
- Noter le temps réellement passé sur chaque user story.
- Ajouter davantage de tests pour les dernières fonctionnalités.
- Vérifier plus tôt le fonctionnement complet de l'application.
- Mettre à jour la documentation et le journal IA régulièrement.
- Prendre davantage de temps pour comprendre les propositions
  de l'IA avant de les utiliser.

### 5. Conclusion

Ce projet nous a permis de mettre en pratique plusieurs notions
vues en cours, notamment les méthodes agiles, le Planning Poker,
les user stories, les critères d'acceptation, les tests unitaires
et l'intégration continue.

Nous avons également appris à mieux utiliser Git et GitHub pour
travailler à deux et garder une trace de l'évolution du projet.

Le travail en présentiel et à distance nous a permis de comprendre
l'importance de la communication et de l'organisation dans un
projet informatique.

Enfin, nous avons compris que même lorsqu'une partie du code
est proposée par une IA, nous restons responsables de son
fonctionnement et de sa qualité.