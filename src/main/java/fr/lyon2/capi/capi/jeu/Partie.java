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

    // Position de la fonctionnalité actuelle dans le backlog
    private int indexFonctionnalite = 0;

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
     * Retourne les joueurs de la partie.
     *
     * @return la liste des joueurs
     */
    public List<Joueur> getJoueurs() {
        return joueurs;
    }

    /**
     * Retourne le nombre de joueurs.
     *
     * @return le nombre de joueurs
     */
    public int getNombreJoueurs() {
        return joueurs.size();
    }

    /**
     * Retourne la règle choisie.
     *
     * @return la règle de validation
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
     * Retourne le numéro du tour actuel.
     *
     * @return le numéro du tour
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
     * Remet le numéro du tour à 1.
     */
    public void reinitialiserTour() {
        numeroTour = 1;
    }

    /**
     * Retourne la position de la fonctionnalité actuelle.
     *
     * @return l'index de la fonctionnalité
     */
    public int getIndexFonctionnalite() {
        return indexFonctionnalite;
    }

    /**
     * Récupère la fonctionnalité à estimer.
     *
     * @param backlog le backlog du projet
     * @return la fonctionnalité actuelle
     * @throws IllegalStateException si la partie est terminée
     */
    public Fonctionnalite fonctionnaliteActuelle(Backlog backlog) {

        if (estTerminee(backlog)) {
            throw new IllegalStateException("La partie est terminée");
        }

        return backlog.getFonctionnalites().get(indexFonctionnalite);
    }

    /**
     * Enregistre la difficulté validée et passe
     * à la fonctionnalité suivante.
     *
     * @param backlog le backlog du projet
     * @param difficulte la difficulté retenue
     * @throws IllegalStateException si la partie est terminée
     * @throws IllegalArgumentException si la difficulté est absente
     */
    public void validerFonctionnalite(Backlog backlog, String difficulte) {

        if (difficulte == null || difficulte.isBlank()) {
            throw new IllegalArgumentException("Difficulté invalide");
        }

        // Enregistrer la difficulté
        fonctionnaliteActuelle(backlog).setDifficulte(difficulte);

        // Passer à la fonctionnalité suivante
        indexFonctionnalite++;

        // Recommencer au premier tour
        reinitialiserTour();
    }

    /**
     * Vérifie si toutes les fonctionnalités ont été estimées.
     *
     * @param backlog le backlog du projet
     * @return true si la partie est terminée, false sinon
     */
    public boolean estTerminee(Backlog backlog) {
        return indexFonctionnalite >= backlog.getFonctionnalites().size();
    }

    /**
     * Recommence au début du backlog.
     */
    public void reinitialiserProgression() {
        indexFonctionnalite = 0;
        reinitialiserTour();
    }

    /**
     * Reprend une partie à partir des informations sauvegardées.
     *
     * @param pseudos les pseudos des joueurs
     * @param regle la règle choisie
     * @param numeroTour le numéro du tour sauvegardé
     * @param indexFonctionnalite la position dans le backlog
     * @param backlog le backlog sauvegardé
     * @return la partie restaurée
     * @throws IllegalArgumentException si les informations sont invalides
     */
    public static Partie reprendre(
            List<String> pseudos,
            MoteurRegles.Regle regle,
            int numeroTour,
            int indexFonctionnalite,
            Backlog backlog) {

        // Vérifier la règle de validation
        if (regle == null) {
            throw new IllegalArgumentException("Règle invalide");
        }

        // Vérifier le numéro du tour
        if (numeroTour < 1) {
            throw new IllegalArgumentException("Numéro du tour invalide");
        }

        // Vérifier le contenu du backlog
        if (backlog == null || backlog.getFonctionnalites() == null
                || backlog.getFonctionnalites().isEmpty()) {

            throw new IllegalArgumentException("Backlog invalide");
        }

        // Vérifier la position dans le backlog
        if (indexFonctionnalite < 0 ||
                indexFonctionnalite >= backlog.getFonctionnalites().size()) {

            throw new IllegalArgumentException(
                    "Position de la fonctionnalité invalide"
            );
        }

        // Créer la partie avec les joueurs sauvegardés
        Partie partie = new Partie(pseudos);

        // Restaurer les informations de la partie
        partie.regle = regle;
        partie.numeroTour = numeroTour;
        partie.indexFonctionnalite = indexFonctionnalite;

        return partie;
    }
}