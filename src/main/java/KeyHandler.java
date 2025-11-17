import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {

    boolean upPressed = false;
    boolean downPressed = false;
    boolean leftPressed = false;
    boolean rightPressed = false;
    boolean shiftPressed = false;

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();

        switch (keyCode) {
            case KeyEvent.VK_Q:
            case KeyEvent.VK_ESCAPE:
                System.exit(0); break; // fixme
            case KeyEvent.VK_W:
                upPressed = true; break;
            case KeyEvent.VK_A:
                leftPressed = true; break;
            case KeyEvent.VK_S:
                downPressed = true; break;
            case KeyEvent.VK_D:
                rightPressed = true; break;
            case KeyEvent.VK_SHIFT:
                shiftPressed = true; break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int keyCode = e.getKeyCode();

        switch (keyCode) {
            case KeyEvent.VK_W -> upPressed = false;
            case KeyEvent.VK_A -> leftPressed = false;
            case KeyEvent.VK_S -> downPressed = false;
            case KeyEvent.VK_D -> rightPressed = false;
            case KeyEvent.VK_SHIFT -> shiftPressed = false;
        }
    }
}
