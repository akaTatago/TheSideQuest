package viewer.elements;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.elements.Element;
import model.elements.PlayerCharacter;


public class PlayerCharacterViewer implements ElementViewer<PlayerCharacter> {

    @Override
    public void draw(PlayerCharacter playerCharacter, TextGraphics graphics) {
        graphics.setForegroundColor(playerCharacter.getSprite().getColor());

        if(playerCharacter.getSprite().isBold()){
            graphics.enableModifiers(SGR.BOLD);
        }
        if(playerCharacter.getSprite().isItalic()){
            graphics.enableModifiers(SGR.ITALIC);
        }

        graphics.putString(new TerminalPosition(playerCharacter.getPosition().getX(), playerCharacter.getPosition().getY()), playerCharacter.getSprite().getSymbol());
        graphics.clearModifiers();
    }
}

