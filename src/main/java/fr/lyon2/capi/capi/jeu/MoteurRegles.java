package fr.lyon2.capi.capi.jeu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Permet de vérifier si une estimation est validée
 * selon les votes des joueurs et la règle choisie.
 */
public class MoteurRegles {

    /**
     * Les règles de validation disponibles.
     */
    public enum Regle {

        /** Tous les joueurs doivent voter la même valeur. */
        STRICTE,

        /** La médiane est utilisée à partir du deuxième tour. */
        MEDIANE
    }

    /**
     * Représente le résultat d'un tour de vote.
     *
     * @param valide indique si l'estimation est validée
     * @param valeur la valeur retenue ou null si le vote est refusé
     */
    public record Resultat(boolean valide, String valeur) {}

    /**
     * Vérifie les votes selon la règle choisie.
     * Au premier tour, l'unanimité est obligatoire
     * quelle que soit la règle.
     *
     * @param votes la liste des votes des joueurs
     * @param regle la règle de validation choisie
     * @param numeroTour le numéro du tour actuel
     * @return le résultat du vote avec la valeur retenue
     * @throws IllegalArgumentException si la liste des votes
     * est nulle ou vide
     */
    public static Resultat evaluer(List<String> votes,
                                   Regle regle,
                                   int numeroTour) {

        if (votes == null || votes.isEmpty()) {
            throw new IllegalArgumentException("Liste de votes vide");
        }

        // Les cartes spéciales empêchent la validation
        if (votes.contains("?") || votes.contains("café")) {
            return new Resultat(false, null);
        }

        // Vérifier si tous les joueurs ont voté pareil
        boolean memeVote = true;

        for (String vote : votes) {
            if (!vote.equals(votes.get(0))) {
                memeVote = false;
                break;
            }
        }

        // Vérifier l'unanimité au premier tour ou en mode strict
        if (regle == Regle.STRICTE || numeroTour == 1) {
            if (memeVote) {
                return new Resultat(true, votes.get(0));
            }

            return new Resultat(false, null);
        }

        // Appliquer la médiane à partir du deuxième tour
        List<Double> nombres = new ArrayList<>();

        for (String vote : votes) {
            if (vote.equals("1/2")) {
                nombres.add(0.5);
            } else {
                nombres.add(Double.parseDouble(vote));
            }
        }

        // Trier les votes dans l'ordre croissant
        Collections.sort(nombres);

        // Si le nombre de votes est pair, prendre
        // la plus grande des deux valeurs centrales
        int milieu = nombres.size() / 2;
        double mediane = nombres.get(milieu);

        if (mediane == 0.5) {
            return new Resultat(true, "1/2");
        }

        return new Resultat(true, String.valueOf((int) mediane));
    }
}