package BlackJack;

import java.util.*;

/**
 * ---------------------------------------------------------
 * Deck
 * ---------------------------------------------------------
 * Represents a standard 52-card deck.
 *
 * Responsibilities:
 * - Create all cards
 * - Shuffle cards
 * - Draw cards safely
 * - Reset deck when empty
 */
public class Deck {

    /* Stores all cards in the deck */
    private final List<Card> cards = new ArrayList<>();

    /**
     * Constructor initializes and shuffles deck.
     */
    public Deck() {
        reset();
    }

    /**
     * Clears deck, rebuilds all 52 cards, and shuffles.
     */
    public void reset() {
        cards.clear();

        // Create all combinations of suit and value
        for (int suit = 0; suit < 4; suit++) {
            for (int value = 1; value <= 13; value++) {
                cards.add(new Card(value, suit));
            }
        }

        Collections.shuffle(cards);
    }

    /**
     * Draws and removes the top card from the deck.
     * If deck is empty, it automatically resets.
     */
    public Card drawCard() {
        if (cards.isEmpty()) {
            reset();
        }
        return cards.remove(0);
    }

    /**
     * Returns number of remaining cards.
     */
    public int cardsLeft() {
        return cards.size();
    }
}




