package viewer.elements;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.elements.Element;
import model.elements.NPC;

public class NPCViewer implements ElementViewer<NPC> {

    @Override
    public void draw(NPC npc, TextGraphics graphics) {// fixme copied/adapted from player just to 'test'
        graphics.setForegroundColor(npc.getSprite().getColor());

        if(npc.getSprite().isBold()){
            graphics.enableModifiers(SGR.BOLD);
        }
        if(npc.getSprite().isItalic()){
            graphics.enableModifiers(SGR.ITALIC);
        }

        graphics.putString(new TerminalPosition(npc.getPosition().getX(), npc.getPosition().getY()), npc.getSprite().getSymbol());
        graphics.clearModifiers();
    }
}


