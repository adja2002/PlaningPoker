# ADR-01 — Choix du langage et de l'organisation du code

**Contexte**
Nous devions développer une application permettant à une équipe de jouer au Planning Poker.

**Options envisagées**
- Développer une application avec Python et Flask.
- Développer une application avec Java, Spring Boot et Thymeleaf.

**Décision**
Nous avons choisi Java avec Spring Boot pour gérer la logique de l'application et Thymeleaf pour les pages HTML.
Nous avons séparé la logique du jeu dans le package `jeu` et les contrôleurs dans le package `web`.

**Conséquences**
- Cette organisation facilite la compréhension du code et les tests de la logique du jeu.
- En revanche, elle demande de gérer plusieurs classes et de bien comprendre les échanges entre les contrôleurs et les pages HTML.