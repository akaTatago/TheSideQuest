public class Main {
    public static void main(String[] args) {
        GamePanel gamePanel = new GamePanel(3, 16, 12, 60);
        Screen main_screen = new Screen(300, 200, "Test", gamePanel);
    }
}
