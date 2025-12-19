package viewer.elements;

import com.googlecode.lanterna.graphics.TextGraphics;
import model.world.elements.Element;

public interface ElementViewer<T extends Element> {

    void draw(T element, TextGraphics graphics);

}

