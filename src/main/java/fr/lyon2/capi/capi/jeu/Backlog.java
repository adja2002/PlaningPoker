package fr.lyon2.capi.capi.jeu;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente un projet et la liste des fonctionnalités à estimer.
 */
public class Backlog {

    private String projet;
    private List<Fonctionnalite> fonctionnalites = new ArrayList<>();

    /**
     * @return le nom du projet
     */
    public String getProjet() { return projet; }

    /**
     * Modifie le nom du projet.
     *
     * @param projet le nom du projet
     */
    public void setProjet(String projet) { this.projet = projet; }

    /**
     * @return la liste des fonctionnalités à estimer
     */
    public List<Fonctionnalite> getFonctionnalites() {
        return fonctionnalites;
    }

    /**
     * Modifie la liste des fonctionnalités.
     *
     * @param fonctionnalites la nouvelle liste des fonctionnalités
     */
    public void setFonctionnalites(List<Fonctionnalite> fonctionnalites) {
        this.fonctionnalites = fonctionnalites;
    }

    /**
     * Récupère la première fonctionnalité du backlog.
     *
     * @return la première fonctionnalité à estimer
     * @throws IndexOutOfBoundsException si la liste est vide
     */
    public Fonctionnalite premiereFonctionnalite() {
        return fonctionnalites.get(0);
    }
}