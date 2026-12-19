package fr.lyon2.capi.capi.jeu;

/**
 * Représente une fonctionnalité du backlog à estimer.
 */
public class Fonctionnalite {

    private String id;
    private String titre;
    private String difficulte;

    /**
     * Crée une fonctionnalité vide.
     */
    public Fonctionnalite() {
    }

    /**
     * Crée une fonctionnalité avec un identifiant et un titre.
     *
     * @param id l'identifiant de la fonctionnalité
     * @param titre le titre de la fonctionnalité
     */
    public Fonctionnalite(String id, String titre) {
        this.id = id;
        this.titre = titre;
    }

    /**
     * Retourne l'identifiant de la fonctionnalité.
     *
     * @return l'identifiant
     */
    public String getId() { return id; }

    /**
     * Modifie l'identifiant de la fonctionnalité.
     *
     * @param id le nouvel identifiant
     */
    public void setId(String id) { this.id = id; }

    /**
     * Retourne le titre de la fonctionnalité.
     *
     * @return le titre
     */
    public String getTitre() { return titre; }

    /**
     * Modifie le titre de la fonctionnalité.
     *
     * @param titre le nouveau titre
     */
    public void setTitre(String titre) { this.titre = titre; }

    /**
     * Retourne la difficulté estimée par les joueurs.
     *
     * @return la difficulté estimée
     */
    public String getDifficulte() { return difficulte; }

    /**
     * Enregistre la difficulté validée par les joueurs.
     *
     * @param difficulte la difficulté retenue
     */
    public void setDifficulte(String difficulte) {
        this.difficulte = difficulte;
    }
}