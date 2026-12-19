package fr.lyon2.capi.capi.jeu;

/**
 * Représente une fonctionnalité du backlog à estimer.
 */
public class Fonctionnalite {

    private String id;
    private String titre;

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
     * @return l'identifiant de la fonctionnalité
     */
    public String getId() { return id; }

    /**
     * Modifie l'identifiant de la fonctionnalité.
     *
     * @param id le nouvel identifiant
     */
    public void setId(String id) { this.id = id; }

    /**
     * @return le titre de la fonctionnalité
     */
    public String getTitre() { return titre; }

    /**
     * Modifie le titre de la fonctionnalité.
     *
     * @param titre le nouveau titre
     */
    public void setTitre(String titre) { this.titre = titre; }
}