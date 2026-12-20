# ADR-02 — Décisions sur les règles de validation

**Contexte**
Lors de la réalisation de notre table de décision en séance 2, nous avons identifié plusieurs cas particuliers qui nécessitaient des choix de notre part.

**Options et décisions**
- Pour une médiane avec un nombre pair de votes, nous pouvions calculer la moyenne des deux valeurs centrales ou choisir l'une des deux. Nous avons retenu la valeur supérieure pour conserver une carte existante.
- Pour la carte « ? », nous avons choisi de recommencer le vote au lieu de l'ignorer afin de permettre aux joueurs de demander des précisions.
- Pour la carte café, nous avons choisi de sauvegarder la partie uniquement lorsque tous les joueurs la sélectionnent. Sinon, un nouveau vote est demandé.
- Pour une liste de votes vide, nous avons choisi de lever une exception plutôt que de retourner une valeur par défaut.

**Conséquences**
- Ces décisions permettent de garder des règles simples et des estimations correspondant aux cartes disponibles.
- Cependant, elles peuvent augmenter le nombre de tours et favoriser des estimations plus élevées lorsque le nombre de votes est pair.