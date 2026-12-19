package fr.lyon2.capi.capi.web;

import fr.lyon2.capi.capi.jeu.Backlog;
import fr.lyon2.capi.capi.jeu.Partie;
import fr.lyon2.capi.capi.jeu.RepriseJson;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * Gère la reprise d'une partie à partir
 * d'un fichier de sauvegarde JSON.
 */
@Controller
public class RepriseController {

    /**
     * Charge une sauvegarde et reprend la partie.
     *
     * @param fichier le fichier JSON de sauvegarde
     * @param session contient les informations de la partie
     * @param model les données envoyées à la page HTML
     * @return la page de vote ou la page d'accueil en cas d'erreur
     */
    @PostMapping("/reprise")
    public String reprendrePartie(
            @RequestParam("fichier") MultipartFile fichier,
            HttpSession session,
            Model model) {

        try {
            // Vérifier que le fichier n'est pas vide
            if (fichier.isEmpty()) {
                throw new IllegalArgumentException(
                        "Veuillez choisir un fichier de sauvegarde"
                );
            }

            // Lire les informations de la sauvegarde
            RepriseJson.ResultatReprise resultat =
                    RepriseJson.charger(fichier.getInputStream());

            // Récupérer la partie et le backlog
            Partie partie = resultat.partie();
            Backlog backlog = resultat.backlog();

            // Enregistrer les informations dans la session
            session.setAttribute("partie", partie);
            session.setAttribute("backlog", backlog);

            // Supprimer les anciens votes
            session.removeAttribute("tour");

            // Reprendre le vote sur la fonctionnalité actuelle
            return "redirect:/vote";

        } catch (IllegalArgumentException | IOException e) {

            model.addAttribute("erreur", e.getMessage());

            return "accueil";
        }
    }
}