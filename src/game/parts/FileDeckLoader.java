package game.parts;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Stack;

public class FileDeckLoader implements DeckLoader {

    @Override
    public Stack<Card> loadCards(String filePath, AbstractCardFactory factory) {
        Stack<Card> deck = new Stack<>();
        try (Scanner scanner = new Scanner(new File(filePath))) {
            while (scanner.hasNextLine()) {
                String data = scanner.nextLine();
                if (data.trim().isEmpty()) continue;

                // Expected Format: [Title] - (Description)
                // We split by " - " first
                String[] parts = data.split(" - ");

                if (parts.length >= 2) {
                    String rawTitle = parts[0].trim();       // e.g., "[Absurd]"
                    String rawDesc = parts[1].trim();        // e.g., "(ridiculous, senseless, foolish)"

                    // Clean the Title: Remove [ and ]
                    String title = rawTitle.replace("[", "").replace("]", "");

                    // Clean the Description: Remove ( and )
                    String description = rawDesc.replace("(", "").replace(")", "");

                    deck.add(factory.createCard(title, description));
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Could not load deck: " + filePath);
        }
        return deck;
    }
}
