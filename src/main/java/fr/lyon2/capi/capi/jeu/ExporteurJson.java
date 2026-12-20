package fr.lyon2.capi.capi.jeu;

import tools.jackson.databind.ObjectMapper;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Permet d'exporter les résultats d'une partie
 * dans un fichier JSON.
 */
public class ExporteurJson {

    private static final ObjectMapper ECRITURE_JSON = new ObjectMapper();

    /**
     * Crée l'exporteur JSON.
     */
    private ExporteurJson() {
    }

    /**
     * Transforme les résultats de la partie en JSON.
     *
     * @param backlog le backlog avec les difficultés estimées
     * @param partie la partie terminée
     * @return les résultats au format JSON
     * @throws IllegalStateException si la partie n'est pas terminée
     */
    public static String exporter(Backlog backlog, Partie partie) {

        // Vérifier que toutes les fonctionnalités sont estimées
        if (!partie.estTerminee(backlog)) {
            throw new IllegalStateException(
                    "La partie n'est pas encore terminée"
            );
        }

        // Regrouper les informations à exporter
        Map<String, Object> resultats = new LinkedHashMap<>();

        resultats.put("projet", backlog.getProjet());
        resultats.put("regle", partie.getRegle());
        resultats.put("fonctionnalites", backlog.getFonctionnalites());

        // Transformer les résultats en JSON
        return ECRITURE_JSON.writerWithDefaultPrettyPrinter()
                .writeValueAsString(resultats);
    }
}