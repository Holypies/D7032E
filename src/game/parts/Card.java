package game.parts;

public interface Card {
    String getTitle();
    String getDescription();
    String getType();
}

abstract class Card_Base implements Card{
    private final String title;
    private final String description;
    private final String type;

    Card_Base(String title, String description, String type) {
        this.title = title;
        this.description = description;
        this.type = type;
    }

    public String getTitle() {
        return this.title;
    }

    public String getDescription() {
        return this.description;
    }
    public String getType(){
        return this.type;
    }
}



class GreenAppleCard extends Card_Base {

    GreenAppleCard(String title, String description) {
        super(title,description, "GreenApple");
    }

}

class RedAppleCard extends Card_Base {

    RedAppleCard(String title, String description) {
        super(title,description, "RedApple");
    }
}
