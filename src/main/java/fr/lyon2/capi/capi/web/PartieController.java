package fr.lyon2.capi.capi.web;

import fr.lyon2.capi.capi.jeu.Backlog;
import fr.lyon2.capi.capi.jeu.ChargeurBacklog;
import fr.lyon2.capi.capi.jeu.Partie;
import fr.lyon2.capi.capi.jeu.Tour;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

/**
 * Gère les différentes pages de l'application de Planning Poker
 * et les actions des joueurs.
 */
@Controller
public class PartieController {

    /**
     * Affiche la page d'accueil.
     *
     * @return la page de saisie du nombre de joueurs
     */
    @GetMapping("/")
    public String accueil() {
        return "accueil";
    }

    /**
     * Affiche un champ de saisie pour chaque joueur.
     *
     * @param nombreJoueurs le nombre de joueurs choisi
     * @param model les données envoyées à la page HTML
     * @return la page de saisie des pseudos
     */
    @PostMapping("/pseudos")
    public String pseudos(
            @RequestParam("nombreJoueurs") int nombreJoueurs,
            Model model) {

        model.addAttribute("nombreJoueurs", nombreJoueurs);
        return "pseudos";
    }

    /**
     * Crée une partie avec les pseudos des joueurs.
     *
     * @param pseudos la liste des pseudos
     * @param session permet de garder les informations de la partie
     * @param model les données envoyées à la page HTML
     * @return la page de configuration de la partie
     */
    @PostMapping("/partie")
    public String creerPartie(
            @RequestParam("pseudos") List<String> pseudos,
            HttpSession session,
            Model model) {

        Partie partie = new Partie(pseudos);
        session.setAttribute("partie", partie);
        model.addAttribute("partie", partie);

        return "partie";
    }

    /**
     * Charge le fichier JSON et affiche la première fonctionnalité.
     *
     * @param fichier le fichier JSON du backlog
     * @param session permet de garder les informations du backlog
     * @param model les données envoyées à la page HTML
     * @return la page du backlog ou la page de configuration
     * en cas d'erreur
     */
    @PostMapping("/backlog")
    public String chargerBacklog(
            @RequestParam("fichier") MultipartFile fichier,
            HttpSession session,
            Model model) {

        try {
            Backlog backlog = ChargeurBacklog.charger(
                    fichier.getInputStream());

            session.setAttribute("backlog", backlog);

            // Un nouveau backlog démarre un nouveau tour
            session.removeAttribute("tour");

            model.addAttribute("backlog", backlog);
            model.addAttribute("fonctionnalite",
                    backlog.premiereFonctionnalite());

            return "backlog";

        } catch (IllegalArgumentException | IOException e) {
            model.addAttribute("partie",
                    session.getAttribute("partie"));
            model.addAttribute("erreur", e.getMessage());

            return "partie";
        }
    }

    /**
     * Affiche les cartes disponibles pour le joueur qui doit voter.
     *
     * @param session contient les informations de la partie
     * @param model les données envoyées à la page HTML
     * @return la page de vote ou une redirection vers la révélation
     */
    @GetMapping("/vote")
    public String vote(HttpSession session, Model model) {

        Tour tour = (Tour) session.getAttribute("tour");

        if (tour == null) {
            Partie partie = (Partie) session.getAttribute("partie");
            tour = new Tour(partie.getJoueurs());
            session.setAttribute("tour", tour);
        }

        if (tour.estTermine()) {
            return "redirect:/revelation";
        }

        Backlog backlog = (Backlog) session.getAttribute("backlog");

        model.addAttribute("joueur", tour.joueurQuiVote());
        model.addAttribute("cartes", Tour.CARTES);
        model.addAttribute("fonctionnalite",
                backlog.premiereFonctionnalite());

        return "vote";
    }

    /**
     * Enregistre la carte choisie par le joueur.
     *
     * @param carte la carte choisie
     * @param session contient les informations du tour
     * @return une redirection vers le joueur suivant
     * ou vers la révélation des votes
     */
    @PostMapping("/vote")
    public String voter(
            @RequestParam("carte") String carte,
            HttpSession session) {

        Tour tour = (Tour) session.getAttribute("tour");

        tour.voter(carte);

        return tour.estTermine()
                ? "redirect:/revelation" : "redirect:/vote";
    }

    /**
     * Affiche les votes lorsque tous les joueurs ont voté.
     *
     * @param session contient les informations de la partie
     * @param model les données envoyées à la page HTML
     * @return la page de révélation des votes
     * @throws IllegalStateException si le tour n'est pas terminé
     */
    @GetMapping("/revelation")
    public String revelation(HttpSession session, Model model) {

        Tour tour = (Tour) session.getAttribute("tour");
        Partie partie = (Partie) session.getAttribute("partie");
        Backlog backlog = (Backlog) session.getAttribute("backlog");

        model.addAttribute("joueurs", partie.getJoueurs());
        model.addAttribute("votes", tour.reveler());
        model.addAttribute("fonctionnalite",
                backlog.premiereFonctionnalite());

        return "revelation";
    }

    /**
     * Recommence un tour de vote sur la même fonctionnalité.
     *
     * @param session contient les informations du tour
     * @return une redirection vers la page de vote
     */
    @PostMapping("/nouveau-tour")
    public String nouveauTour(HttpSession session) {

        session.removeAttribute("tour");

        return "redirect:/vote";
    }
}