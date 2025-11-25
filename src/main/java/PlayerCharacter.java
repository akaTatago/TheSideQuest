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

    public Position moveUp() {
        return new Position(this.getPosition().getX(), this.getPosition().getY() - 1);
    }

    public Position moveDown() {
        return new Position(this.getPosition().getX(), this.getPosition().getY() + 1);
    }

    public Position moveLeft() {
        return new Position(this.getPosition().getX() - 1, this.getPosition().getY());
    }

    public Position moveRight() {
        return new Position(this.getPosition().getX() + 1, this.getPosition().getY());
    }


    public void update(Command action){
        if(action == Command.UP){
            setPosition(moveUp());
        }
        else if(action == Command.DOWN){
            setPosition(moveDown());
        }
        else if(action == Command.LEFT){
            setPosition(moveLeft());
        }
        else if(action == Command.RIGHT){
            setPosition(moveRight());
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

