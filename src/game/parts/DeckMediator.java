package game.parts;

public class DeckMediator {

    private final Deck greenAppleDeck;
    private final Deck redAppleDeck;

    // DIP: Inject the specific decks we want to use
    public DeckMediator(Deck greenAppleDeck, Deck redAppleDeck) {
        this.greenAppleDeck = greenAppleDeck;
        this.redAppleDeck = redAppleDeck;
    }

    public Card drawFromGreenDeck() {
        // Safe drawing could happen here (check for empty)
        return this.greenAppleDeck.drawCard();
    }

    public Card drawFromRedDeck() {
        return this.redAppleDeck.drawCard();
    }

    public void shuffleGreenDeck() {
        this.greenAppleDeck.shuffleDeck();
    }

    public void shuffleRedDeck() {
        this.redAppleDeck.shuffleDeck();
    }
}