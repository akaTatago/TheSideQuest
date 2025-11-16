import javax.swing.*;
import java.io.*;
import java.awt.*;

public class Screen extends JComponent {
    private int width;
    private int height;
    private String name;

    public Screen(int width, int height, String name, GamePanel gamePanel) {
        this.width = width;
        this.height = height;
        this.name = name;

        JFrame screen = new JFrame();
        screen.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        screen.setTitle(name);
        //screen.setPreferredSize(new Dimension(width, height));
        screen.setResizable(false);
        screen.getContentPane().add(this);

        screen.add(gamePanel);

        screen.pack();
        screen.setLocationRelativeTo(null); // Center
        screen.setVisible(true);

        gamePanel.startGameThread();
    }

    public void paintComponent(Graphics g) {
        // onde os objetos (formas, imagens, texto, etc) aparecem / são criados
    }

    private void redraw() throws IOException {
        // onde os objetos "se mexem"
        repaint();
    }

//    public void start() {
//        Thread gameThread = new Thread() {
//            public void run() {
//                while(true) {
//                    try {
//                        redraw();
//                    } catch (IOException | InterruptedException e) {
//                        throw new RuntimeException(e);
//                    }
//
//                    //if (key.getKeyType() == KeyType.Character && key.getCharacter() == ('q'))
//                    //    screen.close();
//                    //if (key.getKeyType() == KeyType.EOF)
//                    //    break;
//                }
//            }
//        };
//        gameThread.start();
//    }
}
