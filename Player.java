package BlackJack;

/**
 * ---------------------------------------------------------
 * ComputerPlayer
 * ---------------------------------------------------------
 * Represents the dealer AI.
 *
 * Rule:
 * - Dealer hits until score >= 17
 */
public class ComputerPlayer extends Player {

    /**
     * Determines if dealer should hit.
     */
    public boolean shouldHit() {
        return getScore() < 17;
    }
}




