package game.parts;

public class GreenAppleFactory implements AbstractCardFactory{
    public Card createCard(String title, String description){
        return new GreenAppleCard(title, description);
    }
}
