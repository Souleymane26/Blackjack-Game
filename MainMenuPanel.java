package BlackJack;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

/**
 * ---------------------------------------------------------
 * HighScoreManager
 * ---------------------------------------------------------
 * Handles saving and loading high scores.
 *
 * Data format:
 * name,score,date
 */
public class HighScoreManager {

    private static final String FILE = "highscoree.txt";

    /**
     * Saves a new high score.
     */
    public static void save(String name, int score) {
        try (FileWriter fw = new FileWriter(FILE, true)) {
            fw.write(name + "," + score + "," + LocalDate.now() + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Loads all high scores from file.
     */
    public static List<String> load() {
        List<String> scores = new ArrayList<>();
        File file = new File(FILE);

        if (!file.exists()) return scores;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                scores.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return scores;
    }
}


