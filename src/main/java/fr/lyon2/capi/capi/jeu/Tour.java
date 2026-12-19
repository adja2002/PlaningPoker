package fr.lyon2.capi.capi.jeu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Gère un tour de vote dans une partie de Planning Poker.
 * Chaque joueur vote à son tour sans voir les votes des autres.
 */
public class Tour {

    /**
     * Liste des cartes que les joueurs peuvent choisir.
     */
    public static final List<String> CARTES =
            List.of("0", "1/2", "1", "2", "3", "5", "8",
                    "13", "20", "40", "100", "?", "café");

    private final List<Joueur> joueurs;
    private final List<String> votes = new ArrayList<>();

    /**
     * Crée un nouveau tour de vote.
     *
     * @param joueurs la liste des joueurs de la partie
     */
    public Tour(List<Joueur> joueurs) {
        this.joueurs = joueurs;
    }

    /**
     * Détermine le joueur qui doit voter.
     *
     * @return le joueur suivant ou null si tout le monde a voté
     */
    public Joueur joueurQuiVote() {
        if (estTermine()) {
            return null;
        }
        return joueurs.get(votes.size());
    }

    /**
     * Enregistre la carte choisie par le joueur.
     *
     * @param carte la carte choisie
     * @throws IllegalStateException si tous les joueurs ont déjà voté
     * @throws IllegalArgumentException si la carte est inconnue
     */
    public void voter(String carte) {
        if (estTermine()) {
            throw new IllegalStateException("Tous les joueurs ont déjà voté");
        }
        if (!CARTES.contains(carte)) {
            throw new IllegalArgumentException("Carte inconnue : " + carte);
        }
        votes.add(carte);
    }

    /**
     * Vérifie si tous les joueurs ont voté.
     *
     * @return true si le tour est terminé, false sinon
     */
    public boolean estTermine() {
        return votes.size() == joueurs.size();
    }

    /**
     * Révèle les votes une fois que tous les joueurs ont voté.
     *
     * @return la liste non modifiable des votes dans l'ordre des joueurs
     * @throws IllegalStateException si le tour n'est pas terminé
     */
    public List<String> reveler() {
        if (!estTermine()) {
            throw new IllegalStateException(
                    "Les votes ne sont révélés que lorsque tous les joueurs ont voté"
            );
        }
        return Collections.unmodifiableList(votes);
    }
}