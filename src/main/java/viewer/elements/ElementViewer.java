package viewer.elements;

import com.googlecode.lanterna.graphics.TextGraphics;
import model.elements.Element;

public interface ElementViewer<T extends Element> {

    void draw(T element, TextGraphics graphics);

}

