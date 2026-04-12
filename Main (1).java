package BlackJack;

import gui.MainMenuPanel;
import javax.swing.*;

/**
 * ---------------------------------------------------------
 * Main
 * ---------------------------------------------------------
 * Application entry point.
 *
 * Responsibilities:
 * - Create main window
 * - Hold shared GameEngine
 * - Switch GUI panels
 */
public class Main extends JFrame {

    private final GameEngine engine = new GameEngine();

    public Main() {
        setTitle("BLACKJACK GAME");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setContentPane(new MainMenuPanel(this));
        setVisible(true);
    }

    public GameEngine getEngine() {
        return engine;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
}






