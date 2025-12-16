package viewer;

import model.GUI;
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
        drawElements(gui);
    }

    protected abstract void drawElements(GUI gui);
}