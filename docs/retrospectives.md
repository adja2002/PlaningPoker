# Rétrospectives du projet CAPI – Planning Poker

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

Nous avons également apprécié plusieurs pratiques :

- Le découpage du cas d'utilisation CU-01 en user stories, qui nous
  a permis de mieux organiser notre travail.
- La rédaction des critères d'acceptation avant le développement,
  qui nous a aidés à comprendre les règles du jeu.
- Le walking skeleton, qui nous a permis d'obtenir rapidement une
  première version fonctionnelle de l'application.
- La séparation entre les packages `jeu` et `web`, qui nous a permis
  de tester la logique du jeu indépendamment de l'interface.
- L'intégration continue avec GitHub Actions pour automatiser
  l'exécution des tests.

### 2. Ce qui a posé problème

Au début du projet, nous avons rencontré des difficultés avec Git.
Le code de l'US-01 a été envoyé directement sur la branche `main`
car nous avions oublié de créer une branche avant de commencer.

Nous avons également rencontré plusieurs problèmes techniques :

- Une erreur 500 liée au mauvais emplacement des fichiers HTML.
- Une erreur 404 liée à la configuration du contrôleur.
- Des erreurs de compilation causées par du code placé dans
  les mauvais fichiers.
- Des difficultés avec la configuration de JAVA_HOME et
  l'utilisation de Git.

Pour les deux dernières séances, nous avons davantage travaillé
à distance, notamment à cause des grèves et de nos disponibilités.

Il était parfois difficile de trouver un créneau commun pour
programmer ensemble ou relire les pull requests. Nous avons donc
dû avancer individuellement sur certaines tâches.

### 3. Les améliorations décidées

À la suite de ces difficultés, nous avons décidé de :

- Créer une branche avant de commencer une nouvelle fonctionnalité.
- Vérifier la branche utilisée avec `git branch`.
- Faire des commits réguliers avec des messages explicites.
- Utiliser les pull requests pour faciliter les relectures.
- Vérifier les fichiers avant de modifier le code.
- Relire et comprendre les propositions de l'IA.
- Exécuter régulièrement les tests.

### 4. Suivi des améliorations

Nous avons appliqué plusieurs de ces améliorations pendant
la suite du projet.

Par exemple, nous avons créé des branches différentes pour
l'intégration des règles, la progression du backlog, la sauvegarde
café, la reprise de partie, l'historique des votes et l'amélioration
de l'interface graphique.

Nous avons également réalisé plusieurs commits pour une même
fonctionnalité afin de mieux suivre son évolution.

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

| User story | Estimation initiale | Temps réel | Difficultés rencontrées |
|---|---|---|---|
| US-01 – Saisie des joueurs | 3 points | À compléter | Erreur 500 et gestion des branches Git |
| US-07 – Chargement du backlog JSON | 8 points | À compléter | Lecture du JSON et gestion des fichiers invalides |
| US-02 – Vote caché | 8 points | À compléter | Gestion des votes et erreurs de placement des fichiers |

Au début, nous avons surtout pris en compte la difficulté du code
dans nos estimations. Nous n'avions pas suffisamment pensé au temps
nécessaire pour configurer les outils, comprendre les erreurs et
corriger les problèmes techniques.

Nous avons compris qu'une fonctionnalité estimée avec peu de points
pouvait quand même prendre beaucoup de temps.

Nous avons aussi compris que les points du Planning Poker représentent
une difficulté relative et qu'ils ne correspondent pas directement
à un nombre d'heures.

Pour un prochain projet, nous prendrons davantage en compte les
difficultés techniques et notre niveau de connaissance des outils.

### 2. Retour sur les pratiques utilisées

#### La programmation en binôme

La programmation en binôme nous a été particulièrement utile
pendant les premières séances.

Pendant que l'un écrivait le code, l'autre pouvait prendre du recul,
repérer certaines erreurs et proposer d'autres solutions.

Le changement régulier des rôles nous permettait également de
participer tous les deux au développement et de mieux comprendre
le fonctionnement de l'application.

Cette pratique était plus facile à appliquer lorsque nous étions
ensemble à la bibliothèque.

#### Les tests d'abord

Le fait de réfléchir aux tests avant de développer nous a aidés
à mieux comprendre les résultats attendus.

Cela a été particulièrement utile pour les règles de validation,
comme l'unanimité au premier tour, la règle stricte et le calcul
de la médiane.

#### L'intégration continue

L'intégration continue avec GitHub Actions nous a permis
d'automatiser l'exécution des tests lors des pull requests vers
`main` et des push sur `main`.

Nous avons également ajouté la génération automatique de la JavaDoc.

Cette pratique nous a permis de vérifier plus facilement que
les modifications apportées ne cassaient pas les fonctionnalités
déjà couvertes par les tests.

#### La pratique qui nous a le plus gênés

La revue croisée a parfois été difficile à organiser,
principalement à cause de nos disponibilités.

Lors du travail à distance, il fallait parfois attendre que
l'autre membre du binôme soit disponible pour relire les
modifications et fusionner les pull requests.

Pour un prochain projet, nous prévoirons dès le départ des
créneaux communs pour le développement et les relectures.

### 3. Utilisation de l'intelligence artificielle

Pendant le projet, nous avons utilisé Claude et ChatGPT.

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

#### Bilan des propositions de l'IA

D'après notre fichier `AI_LOG.md`, nous avons recensé 15 entrées,
dont 7 indiquées comme modifiées.

Ces corrections nous ont permis de comprendre que les propositions
de l'IA doivent être adaptées au contexte de notre application.

Nous avons appris qu'il est important de relire le code proposé,
de comprendre son fonctionnement et de le tester avant de l'intégrer.

### 4. Ce que nous ferions différemment

Si nous devions recommencer ce projet, nous essaierions de :

- Mieux organiser nos disponibilités dès le début.
- Prévoir davantage de temps pour la configuration des outils.
- Travailler plus régulièrement en binôme.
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
travailler à deux.

Le travail en présentiel et à distance nous a permis de comprendre
l'importance de la communication et de l'organisation dans un
projet informatique.