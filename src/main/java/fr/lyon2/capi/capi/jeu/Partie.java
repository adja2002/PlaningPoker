package fr.lyon2.capi.capi.jeu;

import java.util.List;

/**
 * Représente une partie de Planning Poker avec les joueurs,
 * la règle de validation et le numéro du tour.
 */
public class Partie {

    private final List<Joueur> joueurs;

    // Règle de validation choisie pour la partie
    private MoteurRegles.Regle regle = MoteurRegles.Regle.STRICTE;

    // Chaque fonctionnalité commence au premier tour
    private int numeroTour = 1;

    /**
     * Crée une partie à partir des pseudos des joueurs.
     *
     * @param pseudos la liste des pseudos des joueurs
     * @throws IllegalArgumentException si la liste est vide, nulle
     * ou si un pseudo est invalide
     */
    public Partie(List<String> pseudos) {
        if (pseudos == null || pseudos.isEmpty()) {
            throw new IllegalArgumentException("Il faut au moins un joueur");
        }
        this.joueurs = pseudos.stream().map(Joueur::new).toList();
    }

    /**
     * @return la liste des joueurs de la partie
     */
    public List<Joueur> getJoueurs() {
        return joueurs;
    }

    /**
     * @return le nombre de joueurs
     */
    public int getNombreJoueurs() {
        return joueurs.size();
    }

    /**
     * @return la règle de validation choisie
     */
    public MoteurRegles.Regle getRegle() {
        return regle;
    }

    /**
     * Modifie la règle de validation de la partie.
     *
     * @param regle la règle stricte ou médiane
     */
    public void setRegle(MoteurRegles.Regle regle) {
        this.regle = regle;
    }

    /**
     * @return le numéro du tour actuel
     */
    public int getNumeroTour() {
        return numeroTour;
    }

    /**
     * Passe au tour suivant pour la même fonctionnalité.
     */
    public void tourSuivant() {
        numeroTour++;
    }

    /**
     * Remet le numéro du tour à 1 pour une nouvelle fonctionnalité.
     */
    public void reinitialiserTour() {
        numeroTour = 1;
    }
}