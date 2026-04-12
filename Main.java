package BlackJack;

import javax.swing.*;

/**
 * ---------------------------------------------------------
 * Card
 * ---------------------------------------------------------
 * This class represents a single playing card.
 *
 * Responsibilities:
 * - Store card value (1–13)
 * - Store card suit (Clubs, Diamonds, Hearts, Spades)
 * - Load and provide the card image
 * - Provide Blackjack-specific numeric value
 *
 * This class is IMMUTABLE:
 * - Once created, card value and suit cannot change
 */
public class Card {

    /* ---------- Suit Constants ---------- */
    public static final int SPADES = 0;
    public static final int HEARTS = 1;
    public static final int DIAMONDS = 2;
    public static final int CLUBS = 3;

    /* ---------- Card Properties ---------- */
    private final int value;    // 1 = Ace, 11 = Jack, 12 = Queen, 13 = King
    private final int suit;     // One of the suit constants
    private final Icon image;   // Swing icon for card image

    /**
     * Creates a card with a given value and suit.
     *
     * @param value card value (1–13)
     * @param suit  card suit (0–3)
     */
    public Card(int value, int suit) {
        this.value = value;
        this.suit = suit;

        /*
         * Build image filename based on value and suit.
         * Example:
         *  1c.jpg  -> Ace of Clubs
         * 13h.jpg  -> King of Hearts
         */
        String filename = "/cards/" + value;

        switch (suit) {
            case CLUBS -> filename += "c.jpg";
            case DIAMONDS -> filename += "d.jpg";
            case HEARTS -> filename += "h.jpg";
            default -> filename += "s.jpg";
        }

        // Load image from resources folder
        image = new ImageIcon(getClass().getResource(filename));
    }

    /**
     * Returns the Blackjack value of the card.
     * - Face cards count as 10
     * - Ace counts as 11 (adjusted later if needed)
     */
    public int getBlackjackValue() {
        if (value >= 10) return 10;
        if (value == 1) return 11;
        return value;
    }

    /**
     * Returns the card image for GUI display.
     */
    public Icon getImage() {
        return image;
    }
}




