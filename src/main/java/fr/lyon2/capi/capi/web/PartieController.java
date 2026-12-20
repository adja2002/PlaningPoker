package fr.lyon2.capi.capi.web;

import fr.lyon2.capi.capi.jeu.Backlog;
import fr.lyon2.capi.capi.jeu.ChargeurBacklog;
import fr.lyon2.capi.capi.jeu.MoteurRegles;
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

        // Supprimer les informations de l'ancienne partie
        session.removeAttribute("backlog");
        session.removeAttribute("tour");

        model.addAttribute("partie", partie);

        return "partie";
    }

    /**
     * Charge le fichier JSON et enregistre la règle choisie.
     *
     * @param fichier le fichier JSON du backlog
     * @param regle la règle de validation choisie
     * @param session contient les informations de la partie
     * @param model les données envoyées à la page HTML
     * @return la page du backlog ou la page de configuration
     * en cas d'erreur
     */
    @PostMapping("/backlog")
    public String chargerBacklog(
            @RequestParam("fichier") MultipartFile fichier,
            @RequestParam("regle") MoteurRegles.Regle regle,
            HttpSession session,
            Model model) {

        Partie partie = (Partie) session.getAttribute("partie");

        if (partie == null) {
            return "redirect:/";
        }

        try {
            Backlog backlog = ChargeurBacklog.charger(
                    fichier.getInputStream());

            // Enregistrer la règle choisie
            partie.setRegle(regle);

            // Recommencer au début du backlog
            partie.reinitialiserProgression();

            session.setAttribute("backlog", backlog);

            // Supprimer les anciens votes
            session.removeAttribute("tour");

            model.addAttribute("backlog", backlog);
            model.addAttribute("fonctionnalite",
                    partie.fonctionnaliteActuelle(backlog));

            return "backlog";

        } catch (IllegalArgumentException | IOException e) {
            model.addAttribute("partie", partie);
            model.addAttribute("erreur", e.getMessage());

            return "partie";
        }
    }

    /**
     * Affiche les cartes disponibles pour le joueur qui doit voter.
     *
     * @param session contient les informations de la partie
     * @param model les données envoyées à la page HTML
     * @return la page de vote ou une redirection
     */
    @GetMapping("/vote")
    public String vote(HttpSession session, Model model) {

        Tour tour = (Tour) session.getAttribute("tour");
        Partie partie = (Partie) session.getAttribute("partie");
        Backlog backlog = (Backlog) session.getAttribute("backlog");

        if (partie == null || backlog == null) {
            return "redirect:/";
        }

        // Vérifier si toutes les fonctionnalités sont estimées
        if (partie.estTerminee(backlog)) {
            return "redirect:/fin";
        }

        // Créer un tour si aucun tour n'existe
        if (tour == null) {
            tour = new Tour(partie.getJoueurs());
            session.setAttribute("tour", tour);
        }

        // Si tous les joueurs ont voté, révéler les votes
        if (tour.estTermine()) {
            return "redirect:/revelation";
        }

        model.addAttribute("joueur", tour.joueurQuiVote());
        model.addAttribute("cartes", Tour.CARTES);

        // Afficher la fonctionnalité actuelle
        model.addAttribute("fonctionnalite",
                partie.fonctionnaliteActuelle(backlog));

        model.addAttribute("regle", partie.getRegle());
        model.addAttribute("numeroTour", partie.getNumeroTour());

        // Afficher la progression dans le backlog
        model.addAttribute("numeroFonctionnalite",
                partie.getIndexFonctionnalite() + 1);

        model.addAttribute("totalFonctionnalites",
                backlog.getFonctionnalites().size());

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

        if (tour == null || tour.estTermine()) {
            return "redirect:/vote";
        }

        tour.voter(carte);

        return tour.estTermine()
                ? "redirect:/revelation" : "redirect:/vote";
    }

    /**
     * Affiche les votes et vérifie si l'estimation est validée
     * ou si les joueurs souhaitent faire une pause café.
     *
     * @param session contient les informations de la partie
     * @param model les données envoyées à la page HTML
     * @return la page de révélation des votes ou une redirection
     */
    @GetMapping("/revelation")
    public String revelation(HttpSession session, Model model) {

        Tour tour = (Tour) session.getAttribute("tour");
        Partie partie = (Partie) session.getAttribute("partie");
        Backlog backlog = (Backlog) session.getAttribute("backlog");

        if (partie == null || backlog == null) {
            return "redirect:/";
        }

        if (partie.estTerminee(backlog)) {
            return "redirect:/fin";
        }

        if (tour == null || !tour.estTermine()) {
            return "redirect:/vote";
        }

        // Récupérer les votes des joueurs
        List<String> votes = tour.reveler();

        model.addAttribute("joueurs", partie.getJoueurs());
        model.addAttribute("votes", votes);

        model.addAttribute("fonctionnalite",
                partie.fonctionnaliteActuelle(backlog));

        model.addAttribute("regle", partie.getRegle());
        model.addAttribute("numeroTour", partie.getNumeroTour());

        // Vérifier si tous les joueurs ont choisi la carte café
        boolean pauseCafe = tour.tousCafe();

        model.addAttribute("pauseCafe", pauseCafe);

        // En cas de pause café, ne pas calculer l'estimation
        if (pauseCafe) {
            return "revelation";
        }

        // Vérifier les votes avec le moteur de règles
        MoteurRegles.Resultat resultat = MoteurRegles.evaluer(
                votes,
                partie.getRegle(),
                partie.getNumeroTour()
        );

        model.addAttribute("resultat", resultat);

        // Vérifier si on est sur la dernière fonctionnalité
        boolean derniereFonctionnalite =
                partie.getIndexFonctionnalite()
                        == backlog.getFonctionnalites().size() - 1;

        model.addAttribute("derniereFonctionnalite",
                derniereFonctionnalite);

        return "revelation";
    }

    /**
     * Recommence un tour si l'estimation n'est pas validée.
     *
     * @param session contient les informations de la partie
     * @return une redirection vers le vote ou la révélation
     */
    @PostMapping("/nouveau-tour")
    public String nouveauTour(HttpSession session) {

        Partie partie = (Partie) session.getAttribute("partie");
        Tour tour = (Tour) session.getAttribute("tour");
        Backlog backlog = (Backlog) session.getAttribute("backlog");

        if (partie == null || backlog == null) {
            return "redirect:/";
        }

        if (partie.estTerminee(backlog)) {
            return "redirect:/fin";
        }

        if (tour == null || !tour.estTermine()) {
            return "redirect:/vote";
        }

        // Empêcher un nouveau tour pendant la pause café
        if (tour.tousCafe()) {
            return "redirect:/revelation";
        }

        // Vérifier si l'estimation est déjà validée
        MoteurRegles.Resultat resultat = MoteurRegles.evaluer(
                tour.reveler(),
                partie.getRegle(),
                partie.getNumeroTour()
        );

        if (resultat.valide()) {
            return "redirect:/revelation";
        }

        // Passer au tour suivant
        partie.tourSuivant();

        // Supprimer les anciens votes
        session.removeAttribute("tour");

        return "redirect:/vote";
    }

    /**
     * Enregistre la difficulté validée et passe
     * à la fonctionnalité suivante.
     *
     * @param session contient les informations de la partie
     * @return une redirection vers le vote ou la fin de partie
     */
    @PostMapping("/fonctionnalite-suivante")
    public String fonctionnaliteSuivante(HttpSession session) {

        Partie partie = (Partie) session.getAttribute("partie");
        Backlog backlog = (Backlog) session.getAttribute("backlog");
        Tour tour = (Tour) session.getAttribute("tour");

        if (partie == null || backlog == null) {
            return "redirect:/";
        }

        if (partie.estTerminee(backlog)) {
            return "redirect:/fin";
        }

        if (tour == null || !tour.estTermine()) {
            return "redirect:/vote";
        }

        // Ne pas avancer pendant la pause café
        if (tour.tousCafe()) {
            return "redirect:/revelation";
        }

        // Récupérer le résultat du vote
        MoteurRegles.Resultat resultat = MoteurRegles.evaluer(
                tour.reveler(),
                partie.getRegle(),
                partie.getNumeroTour()
        );

        // Ne pas avancer si l'estimation est refusée
        if (!resultat.valide()) {
            return "redirect:/revelation";
        }

        // Enregistrer la difficulté et avancer dans le backlog
        partie.validerFonctionnalite(backlog, resultat.valeur());

        // Supprimer les votes de la fonctionnalité précédente
        session.removeAttribute("tour");

        if (partie.estTerminee(backlog)) {
            return "redirect:/fin";
        }

        return "redirect:/vote";
    }

    /**
     * Affiche le bilan de la partie avec les difficultés estimées.
     *
     * @param session contient les informations de la partie
     * @param model les données envoyées à la page HTML
     * @return la page de fin de partie ou une redirection
     */
    @GetMapping("/fin")
    public String finPartie(HttpSession session, Model model) {

        Partie partie = (Partie) session.getAttribute("partie");
        Backlog backlog = (Backlog) session.getAttribute("backlog");

        if (partie == null || backlog == null) {
            return "redirect:/";
        }

        // Empêcher l'accès au bilan avant la fin de la partie
        if (!partie.estTerminee(backlog)) {
            return "redirect:/vote";
        }

        model.addAttribute("backlog", backlog);
        model.addAttribute("regle", partie.getRegle());
        model.addAttribute("joueurs", partie.getJoueurs());

        return "fin";
    }
}