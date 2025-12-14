package viewer;

import model.GUI;
import model.InfoBar;

import java.io.IOException;

public abstract class Viewer<T> {
    private T model;

    public Viewer(T model) {
        this.model = model;
    }

    public T getModel() {
        return model;
    }

    public void draw(GUI gui) throws IOException {
        gui.clear();
        drawElements(gui);
        gui.refresh();
    }

    public void draw(GUI gui, InfoBar infoBar) throws IOException {
        gui.clear();
        drawElements(gui);
        InfoBarViewer infoBarViewer = new InfoBarViewer(gui.getHeight()-8,gui.getWidth(), gui.getHeight());
        infoBarViewer.draw(infoBar,gui.getScreen().newTextGraphics());
        gui.refresh();
    }

    protected abstract void drawElements(GUI gui);
}
