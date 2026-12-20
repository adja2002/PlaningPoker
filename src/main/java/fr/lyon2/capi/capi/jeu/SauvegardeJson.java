package fr.lyon2.capi.capi.jeu;

import tools.jackson.databind.ObjectMapper;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Permet de sauvegarder une partie de Planning Poker
 * dans un fichier JSON.
 */
public class SauvegardeJson {

    private static final ObjectMapper ECRITURE_JSON = new ObjectMapper();

    /**
     * Empêche la création d'un objet SauvegardeJson.
     */
    private SauvegardeJson() {
    }

    /**
     * Transforme les informations de la partie en JSON.
     *
     * @param partie la partie en cours
     * @param backlog le backlog du projet
     * @return les informations de la partie au format JSON
     * @throws IllegalStateException si la partie est terminée
     */
    public static String sauvegarder(Partie partie, Backlog backlog) {

        // Vérifier que la partie n'est pas terminée
        if (partie.estTerminee(backlog)) {
            throw new IllegalStateException(
                    "La partie est déjà terminée"
            );
        }

        // Récupérer les pseudos des joueurs
        List<String> pseudos = partie.getJoueurs()
                .stream()
                .map(Joueur::pseudo)
                .toList();

        // Regrouper les informations de la partie
        Map<String, Object> sauvegarde = new LinkedHashMap<>();

        sauvegarde.put("joueurs", pseudos);
        sauvegarde.put("regle", partie.getRegle());
        sauvegarde.put("numeroTour", partie.getNumeroTour());
        sauvegarde.put("indexFonctionnalite",
                partie.getIndexFonctionnalite());
        sauvegarde.put("backlog", backlog);

        // Transformer les informations en JSON
        return ECRITURE_JSON.writerWithDefaultPrettyPrinter()
                .writeValueAsString(sauvegarde);
    }
}