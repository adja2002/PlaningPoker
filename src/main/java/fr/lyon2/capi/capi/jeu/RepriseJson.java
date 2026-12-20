package fr.lyon2.capi.capi.jeu;

import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;

/**
 * Permet de reprendre une partie à partir
 * d'un fichier de sauvegarde JSON.
 */
public class RepriseJson {

    private static final ObjectMapper LECTEUR_JSON = new ObjectMapper();

    /**
     * Empêche la création d'un objet RepriseJson.
     */
    private RepriseJson() {
    }

    /**
     * Représente les informations contenues dans la sauvegarde.
     *
     * @param joueurs les pseudos des joueurs
     * @param regle la règle choisie
     * @param numeroTour le numéro du tour
     * @param indexFonctionnalite la position dans le backlog
     * @param backlog le backlog sauvegardé
     */
    public record Sauvegarde(
            List<String> joueurs,
            MoteurRegles.Regle regle,
            Integer numeroTour,
            Integer indexFonctionnalite,
            Backlog backlog
    ) {}

    /**
     * Regroupe la partie restaurée et son backlog.
     *
     * @param partie la partie restaurée
     * @param backlog le backlog avec les estimations précédentes
     */
    public record ResultatReprise(
            Partie partie,
            Backlog backlog
    ) {}

    /**
     * Lit le fichier JSON et restaure la partie.
     *
     * @param fichier le fichier de sauvegarde
     * @return la partie restaurée et son backlog
     * @throws IllegalArgumentException si le fichier est invalide
     */
    public static ResultatReprise charger(InputStream fichier) {

        Sauvegarde sauvegarde;

        // Lire le fichier JSON
        try {
            sauvegarde = LECTEUR_JSON.readValue(
                    fichier, Sauvegarde.class);

        } catch (Exception e) {
            throw new IllegalArgumentException(
                    "Le fichier de sauvegarde est invalide"
            );
        }

        // Vérifier les informations de la sauvegarde
        if (sauvegarde == null
                || sauvegarde.joueurs() == null
                || sauvegarde.joueurs().isEmpty()
                || sauvegarde.regle() == null
                || sauvegarde.numeroTour() == null
                || sauvegarde.indexFonctionnalite() == null
                || sauvegarde.backlog() == null) {

            throw new IllegalArgumentException(
                    "La sauvegarde est incomplète"
            );
        }

        // Récupérer le backlog sauvegardé
        Backlog backlog = sauvegarde.backlog();

        // Restaurer la partie
        Partie partie = Partie.reprendre(
                sauvegarde.joueurs(),
                sauvegarde.regle(),
                sauvegarde.numeroTour(),
                sauvegarde.indexFonctionnalite(),
                backlog
        );

        // Vérifier les fonctionnalités et les anciennes estimations
        for (int i = 0; i < backlog.getFonctionnalites().size(); i++) {

            Fonctionnalite fonctionnalite =
                    backlog.getFonctionnalites().get(i);

            if (fonctionnalite == null
                    || fonctionnalite.getId() == null
                    || fonctionnalite.getId().isBlank()
                    || fonctionnalite.getTitre() == null
                    || fonctionnalite.getTitre().isBlank()) {

                throw new IllegalArgumentException(
                        "Une fonctionnalité est invalide"
                );
            }

            String difficulte = fonctionnalite.getDifficulte();

            // Les fonctionnalités précédentes doivent être estimées
            if (i < partie.getIndexFonctionnalite()) {

                if (difficulte == null
                        || !Tour.CARTES.contains(difficulte)
                        || difficulte.equals("?")
                        || difficulte.equals("café")) {

                    throw new IllegalArgumentException(
                            "Une estimation précédente est invalide"
                    );
                }

            } else if (difficulte != null) {

                throw new IllegalArgumentException(
                        "Les estimations ne correspondent pas à la progression"
                );
            }
        }

        return new ResultatReprise(partie, backlog);
    }
}