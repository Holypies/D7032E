package game.parts;

public interface Card {
    String getTitle();
    String getDescription();
}

abstract class Card_Base implements Card{
    private final String title;
    private final String description;

    Card_Base(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public String getTitle() {
        return this.title;
    }

    public String getDescription() {
        return this.description;
    }
}



class GreenAppleCard extends Card_Base {

    GreenAppleCard(String title, String description) {
        super(title,description);
    }

}

class RedAppleCard extends Card_Base {

    RedAppleCard(String title, String description) {
        super(title,description);
    }
}
