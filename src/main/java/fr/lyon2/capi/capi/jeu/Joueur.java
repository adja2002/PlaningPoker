package fr.lyon2.capi.capi.jeu;

/**
 * Représente un joueur dans une partie de Planning Poker.
 *
 * @param pseudo le pseudo du joueur
 */
public record Joueur(String pseudo) {

    /**
     * Vérifie que le pseudo du joueur est valide.
     *
     * @throws IllegalArgumentException si le pseudo est nul,
     * vide ou contient uniquement des espaces
     */
    public Joueur {
        if (pseudo == null || pseudo.isBlank()) {
            throw new IllegalArgumentException("Le pseudo ne peut pas être vide");
        }
    }
}