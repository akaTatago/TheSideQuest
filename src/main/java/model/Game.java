package model;

import model.menus.TitleMenu;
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

    public GUI getGui() {
        return gui;
    }
}
