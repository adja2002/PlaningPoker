package fr.lyon2.capi.capi.web;

import fr.lyon2.capi.capi.jeu.Backlog;
import fr.lyon2.capi.capi.jeu.Partie;
import fr.lyon2.capi.capi.jeu.SauvegardeJson;
import fr.lyon2.capi.capi.jeu.Tour;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.nio.charset.StandardCharsets;

/**
 * Gère le téléchargement de la sauvegarde d'une partie
 * lorsque tous les joueurs choisissent la carte café.
 */
@Controller
public class SauvegardeController {

    /**
     * Permet de télécharger la partie en cours au format JSON.
     *
     * @param session contient les informations de la partie
     * @return le fichier JSON de sauvegarde ou une erreur
     * si la sauvegarde n'est pas possible
     */
    @GetMapping("/sauvegarde")
    public ResponseEntity<byte[]> sauvegarderPartie(
            HttpSession session) {

        // Récupérer les informations de la partie
        Partie partie = (Partie) session.getAttribute("partie");
        Backlog backlog = (Backlog) session.getAttribute("backlog");
        Tour tour = (Tour) session.getAttribute("tour");

        // Vérifier que la partie existe
        if (partie == null || backlog == null || tour == null) {
            return ResponseEntity.badRequest().build();
        }

        // Vérifier que la partie n'est pas terminée
        if (partie.estTerminee(backlog)) {
            return ResponseEntity.badRequest().build();
        }

        // Vérifier que tous les joueurs ont choisi la carte café
        if (!tour.tousCafe()) {
            return ResponseEntity.badRequest().build();
        }

        // Récupérer les informations au format JSON
        String json = SauvegardeJson.sauvegarder(partie, backlog);

        // Télécharger le fichier de sauvegarde
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"sauvegarde-cafe.json\"")
                .contentType(MediaType.APPLICATION_JSON)
                .body(json.getBytes(StandardCharsets.UTF_8));
    }
}