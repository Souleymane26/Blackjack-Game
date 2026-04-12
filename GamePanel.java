package BlackJack;

/**
 * ---------------------------------------------------------
 * GameEngine
 * ---------------------------------------------------------
 * Central controller of the Blackjack game.
 *
 * Responsibilities:
 * - Manage deck lifecycle
 * - Manage player and dealer objects
 * - Control rounds
 * - Enforce Blackjack rules
 *
 * IMPORTANT:
 * This class contains NO GUI code.
 * It is purely game logic (MVC principle).
 */
public class GameEngine {

    /* ---------- Core Game Objects ---------- */

    private final Deck deck;              // Shared deck for the game
    private final Player player;           // Human player
    private final ComputerPlayer dealer;   // Dealer (AI)

    /* ---------- Game State ---------- */

    private int round;                     // Current round number

    /**
     * Constructor initializes game objects.
     * A single GameEngine instance is shared
     * across the entire application.
     */
    public GameEngine() {
        deck = new Deck();
        player = new Player();
        dealer = new ComputerPlayer();
        round = 1;
    }

    /**
     * Starts (or restarts) a round.
     *
     * Actions:
     * - Clear player & dealer hands
     * - Deal initial cards
     */
    public void startRound() {
        player.reset();
        dealer.reset();

        // Initial dealing (Blackjack standard)
        player.addCard(deck.drawCard());
        player.addCard(deck.drawCard());
        dealer.addCard(deck.drawCard());
    }

    /**
     * Advances to the next round.
     *
     * This method is called when:
     * - Player starts a new game from menu
     * - Previous round finishes
     */
    public void nextRound() {
        round++;
        startRound();
    }

    /**
     * Player chooses to hit (draw a card).
     */
    public void playerHit() {
        player.addCard(deck.drawCard());
    }

    /* ---------- Getters for GUI ---------- */

    public Player getPlayer() {
        return player;
    }

    public ComputerPlayer getDealer() {
        return dealer;
    }

    public Deck getDeck() {
        return deck;
    }

    /**
     * Returns current round number.
     */
    public int getRound() {
        return round;
    }

    /**
     * Returns number of remaining cards in deck.
     * Used by GUI display.
     */
    public int getRemainingCards() {
        return deck.cardsLeft();
    }
}

