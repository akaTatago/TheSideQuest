import model.GUI;
import model.Game;

public class Main {
    public static void main(String[] args) {
        GUI g = new GUI();
        Game game = new Game(g);
        game.run();
    }
}
