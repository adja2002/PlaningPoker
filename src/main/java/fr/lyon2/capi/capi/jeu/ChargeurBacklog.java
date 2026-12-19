package fr.lyon2.capi.capi.jeu;

import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;

/**
 * Permet de charger un backlog à partir d'un fichier JSON.
 */
public class ChargeurBacklog {

    private static final ObjectMapper LECTEUR_JSON = new ObjectMapper();

    /**
     * Lit le fichier JSON et vérifie que le backlog contient
     * au moins une fonctionnalité.
     *
     * @param fichier le fichier JSON à charger
     * @return le backlog chargé
     * @throws IllegalArgumentException si le fichier est invalide
     * ou si le backlog ne contient aucune fonctionnalité
     */
    public static Backlog charger(InputStream fichier) {
        Backlog backlog;

        try {
            backlog = LECTEUR_JSON.readValue(fichier, Backlog.class);
        } catch (Exception e) {
            throw new IllegalArgumentException(
                    "Le fichier n'est pas un backlog JSON valide"
            );
        }

        if (backlog == null || backlog.getFonctionnalites() == null
                || backlog.getFonctionnalites().isEmpty()) {
            throw new IllegalArgumentException(
                    "Le backlog ne contient aucune fonctionnalité"
            );
        }

        return backlog;
    }
}