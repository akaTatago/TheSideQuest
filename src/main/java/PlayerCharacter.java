import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.StyleSet;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

public class PlayerCharacter extends Element {
    public PlayerCharacter(int x, int y){
        Position pos = new Position(x,y);
        this.setPosition(pos);
        this.setSprite(new Sprite());
    }

    public void update(Command action){
        if(action == Command.UP){
            this.setPosition(new Position(this.getPosition().getX(), this.getPosition().getY() - 1));
        }
        else if(action == Command.DOWN){
            this.setPosition(new Position(this.getPosition().getX(), this.getPosition().getY() + 1));
        }
        else if(action == Command.LEFT){
            this.setPosition(new Position(this.getPosition().getX() - 1, this.getPosition().getY()));
        }
        else if(action == Command.RIGHT){
            this.setPosition(new Position(this.getPosition().getX() + 1, this.getPosition().getY()));
        }
    }

    public void draw(TextGraphics graphics) {
        graphics.setForegroundColor(getSprite().getColor());
        if(this.getSprite().isBold()){
            graphics.enableModifiers(SGR.BOLD);
        }
        if(this.getSprite().isItalic()){
            graphics.enableModifiers(SGR.ITALIC);
        }
        graphics.putString(new TerminalPosition(this.getPosition().getX(), this.getPosition().getY()), this.getSprite().getSymbol());
        graphics.clearModifiers();
    }
}

