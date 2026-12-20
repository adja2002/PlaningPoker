# ADR-01 — Choix du langage et de l'organisation du code

- **Date** : 20/12/2026
- **Statut** : Acceptée
- **Auteurs** : Adja Fatoumata Ndao et Thierno Moussa Diallo
- **Liens** : CU-01, US-01, US-02, US-07, [R0](../../rendus/R0.md), [R1](../../rendus/R1.md), [PR #15](https://github.com/adja2002/PlaningPoker/pull/15)

## Contexte

Nous devions choisir un langage permettant de développer une application de Planning Poker dans le temps disponible, en tenant compte de nos connaissances et de la facilité à réaliser les tests.

## Options envisagées

1. **Python avec Flask** : développement rapide et syntaxe simple, mais nous devions nous familiariser avec l'organisation d'une application Flask.
2. **Java avec Spring Boot et Thymeleaf** : possibilité de générer le projet avec Spring Initializr et de réaliser des tests avec JUnit, mais la configuration demande davantage de temps.

## Décision

Après discussion, nous avons choisi Java 21 avec Spring Boot et Thymeleaf. Nous avons séparé la logique du jeu dans le package `jeu` et les contrôleurs dans le package `web`.

## Conséquences

- **Positives** : cette organisation facilite la compréhension du code, la répartition du travail et les tests de la logique du jeu sans lancer l'interface.
- **Négatives** : elle demande de gérer plusieurs classes, les dépendances Maven et les échanges entre les contrôleurs et les pages HTML.
- **Remise en question** : nous pourrions revoir cette organisation si l'application devait évoluer vers un mode distant avec plusieurs joueurs connectés simultanément.