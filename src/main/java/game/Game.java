package game;

import model.menus.TitleMenu;
import model.saves.Save;
import states.State;
import states.menus.TitleMenuState;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;


public class Game implements Runnable{
    private GUI gui;
    private State state;
    private final Deque<State> stateHistory;
    private Save save;

    public Game(GUI gui) {
        this.gui = gui;
        this.state = new TitleMenuState(new TitleMenu());
        this.stateHistory = new ArrayDeque<>();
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
        if (this.state != null) {
            stateHistory.push(this.state);
        }
        this.state = state;
    }

    public void goToPreviousState() {
        if (!stateHistory.isEmpty()) {
            this.state = stateHistory.pop();
        }
    }

    public void clearAndSetState(State state) {
        stateHistory.clear();
        this.state = state;
    }

    public void setSave(Save save) {
        this.save = save;
    }

    public Save getSave() {
        return save;
    }

    public State getState() {
        return state;
    }

    public boolean hasSave() {
        return save != null;
    }

    //fixme this one might never be used. check later!
    public void clearSave() {
        this.save = null;
    }

    public GUI getGui() {
        return gui;
    }
}
