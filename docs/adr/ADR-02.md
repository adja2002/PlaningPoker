# ADR-02 — Décisions sur les règles de validation

- **Date** : 20/12/2026
- **Statut** : Acceptée
- **Auteurs** : Adja Fatoumata Ndao et Thierno Moussa Diallo
- **Liens** : US-03, US-04, US-05, US-08, CA-03.1, CA-04.1, CA-05.2, [Table de décision R2](../../rendus/R2.md), [PR #9](https://github.com/adja2002/PlaningPoker/pull/9), [PR #10](https://github.com/adja2002/PlaningPoker/pull/10)

## Contexte

Lors de la réalisation de notre table de décision en séance 2, nous avons identifié plusieurs situations pour lesquelles le sujet ne précisait pas entièrement le comportement attendu.

## Options envisagées et décisions

- **Médiane avec un nombre pair de votes** : nous pouvions calculer la moyenne des deux valeurs centrales ou choisir l'une des deux. Nous avons retenu la valeur centrale supérieure pour conserver une carte existante (ligne 8 de R2, CA-05.2).
- **Carte « ? »** : nous pouvions l'ignorer ou recommencer le vote. Nous avons choisi de recommencer le vote pour permettre aux joueurs de demander des précisions.
- **Carte café** : lorsque certains joueurs seulement choisissent cette carte, nous pouvons ignorer leur vote ou demander un nouveau tour. Nous avons retenu le nouveau tour. La sauvegarde est déclenchée uniquement lorsque tous les joueurs choisissent la carte café.
- **Liste de votes vide** : nous pouvions retourner une valeur par défaut ou lever une exception. Nous avons choisi de lever une `IllegalArgumentException` pour éviter de valider une estimation sans vote.

## Conséquences

- **Positives** : les règles restent simples à comprendre et les estimations correspondent aux cartes disponibles.
- **Négatives** : ces décisions peuvent augmenter le nombre de tours et favoriser des estimations plus élevées lorsque le nombre de votes est pair.
- **Remise en question** : nous pourrions revoir ces décisions si les règles du jeu évoluent ou si les utilisateurs souhaitent une autre méthode de calcul de la médiane.