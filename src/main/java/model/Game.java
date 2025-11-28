package model;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import states.State;
import states.TitleMenuState;

import java.io.IOException;


public class Game implements Runnable{
    private GUI gui;
    private State state;

    public Game(GUI gui) {
        this.gui = gui;
        this.state = new TitleMenuState(new TitleMenu());
    }

    public void run(){
        int FPS = 60;
        int frameTime = 1000 / FPS;

        while (this.state != null) {
            long startTime = System.currentTimeMillis();

            try {
                state.update(this, gui);
            } catch (IOException e) {
                e.printStackTrace();
            }

            long elapsedTime = System.currentTimeMillis() - startTime;
            long sleepTime = frameTime - elapsedTime;

            try {
                if (sleepTime > 0) Thread.sleep(sleepTime);
            } catch (InterruptedException ignored) {
            }
        }

        try {
            gui.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void setState(State state) {
        this.state = state;
    }
}
