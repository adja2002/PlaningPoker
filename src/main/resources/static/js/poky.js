// Attendre que la page soit chargée
document.addEventListener("DOMContentLoaded", function () {

    const poky = document.getElementById("poky");
    const message = document.getElementById("poky-message");
    const cartes = document.querySelectorAll(".carte-vote");

    if (!poky || !message) {
        return;
    }

    // Expressions de Poky selon les cartes
    const reactions = {

        "0": {
            expression: "heureux",
            texte: "Zéro ! 😎"
        },

        "1/2": {
            expression: "heureux",
            texte: "Une demi-unité ! ✨"
        },

        "1": {
            expression: "heureux",
            texte: "Un point ! 😊"
        },

        "2": {
            expression: "heureux",
            texte: "Deux points ! 💜"
        },

        "3": {
            expression: "heureux",
            texte: "Trois points ! 🌟"
        },

        "5": {
            expression: "heureux",
            texte: "Cinq points ! 😄"
        },

        "8": {
            expression: "reflexion",
            texte: "Huit points ! 🤔"
        },

        "13": {
            expression: "reflexion",
            texte: "Treize points ! 🧐"
        },

        "20": {
            expression: "surpris",
            texte: "Vingt points ! 👀"
        },

        "40": {
            expression: "surpris",
            texte: "Quarante points ! 😮"
        },

        "100": {
            expression: "surpris",
            texte: "Cent points ! 🤯"
        },

        "?": {
            expression: "reflexion",
            texte: "Besoin de précisions ? 🤔"
        },

        "café": {
            expression: "dort",
            texte: "Une petite pause café ? ☕"
        }
    };

    // Modifier l'expression de la mascotte
    function changerExpression(carte) {

        const reaction = reactions[carte];

        if (reaction) {
            poky.className = "poky " + reaction.expression;
            message.textContent = reaction.texte;
        }
    }

    // Remettre Poky dans son état initial
    function reinitialiserPoky() {
        poky.className = "poky";
        message.textContent = "À toi de choisir ta carte ! 💜";
    }

    // Réagir au survol des cartes
    cartes.forEach(function (carte) {

        carte.addEventListener("mouseenter", function () {
            changerExpression(carte.value);
        });

        carte.addEventListener("mouseleave", function () {
            reinitialiserPoky();
        });

        // Permettre aussi l'utilisation du clavier
        carte.addEventListener("focus", function () {
            changerExpression(carte.value);
        });

        carte.addEventListener("blur", function () {
            reinitialiserPoky();
        });
    });

});