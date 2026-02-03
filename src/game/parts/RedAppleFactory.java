package game.parts;

public class RedAppleFactory implements AbstractCardFactory{
    public Card createCard(String title, String description){
        return new RedAppleCard(title, description);
    }
}

