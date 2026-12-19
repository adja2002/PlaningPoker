package fr.lyon2.capi.capi.web;

import fr.lyon2.capi.capi.jeu.Backlog;
import fr.lyon2.capi.capi.jeu.ExporteurJson;
import fr.lyon2.capi.capi.jeu.Partie;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.nio.charset.StandardCharsets;

/**
 * Gère le téléchargement des résultats d'une partie.
 */
@Controller
public class ExportController {

    /**
     * Permet de télécharger les estimations au format JSON.
     *
     * @param session contient les informations de la partie
     * @return le fichier JSON contenant les résultats
     * ou une erreur si la partie n'est pas terminée
     */
    @GetMapping("/export")
    public ResponseEntity<byte[]> exporterResultats(HttpSession session) {

        Partie partie = (Partie) session.getAttribute("partie");
        Backlog backlog = (Backlog) session.getAttribute("backlog");

        // Vérifier que la partie existe
        if (partie == null || backlog == null) {
            return ResponseEntity.badRequest().build();
        }

        // Empêcher l'export avant la fin de la partie
        if (!partie.estTerminee(backlog)) {
            return ResponseEntity.badRequest().build();
        }

        // Récupérer les résultats au format JSON
        String json = ExporteurJson.exporter(backlog, partie);

        // Télécharger le fichier JSON
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"export-final.json\"")
                .contentType(MediaType.APPLICATION_JSON)
                .body(json.getBytes(StandardCharsets.UTF_8));
    }
}