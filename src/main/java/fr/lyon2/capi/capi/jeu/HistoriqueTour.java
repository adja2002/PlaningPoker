package fr.lyon2.capi.capi.jeu;

import java.util.List;

/**
 * Conserve les informations d'un tour de vote terminé.
 * Permet de consulter les anciens votes d'une fonctionnalité.
 *
 * @param indexFonctionnalite la position de la fonctionnalité
 * @param numeroTour le numéro du tour
 * @param votes les cartes choisies par les joueurs
 * @param valide indique si l'estimation est validée
 * @param valeur la difficulté retenue ou null
 * @param pauseCafe indique si tous les joueurs ont choisi café
 */
public record HistoriqueTour(
        int indexFonctionnalite,
        int numeroTour,
        List<String> votes,
        boolean valide,
        String valeur,
        boolean pauseCafe
) {

    /**
     * Conserve une copie des votes du tour terminé.
     *
     * @param indexFonctionnalite la position de la fonctionnalité
     * @param numeroTour le numéro du tour
     * @param votes les votes des joueurs
     * @param valide le résultat de la validation
     * @param valeur la difficulté retenue
     * @param pauseCafe indique une pause café
     */
    public HistoriqueTour {
        votes = List.copyOf(votes);}
}