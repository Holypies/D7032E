
import game.Apples2Apples;

public class Main {
    public static void main(String[] args) {
        try {
            Apples2Apples app = new Apples2Apples();
            app.run();
        } catch (Exception e) {
            System.err.println("Critical System Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}