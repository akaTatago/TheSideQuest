package model.world.elements.obstacles;

import com.googlecode.lanterna.TextColor;
import model.world.elements.Sprite;
import model.world.elements.item.Item;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class LockedDoorTest {

    @Test
    void testConstructor_BlueColorParsing() {

        Item mockBlueKey = Mockito.mock(Item.class);

        Mockito.when(mockBlueKey.getName()).thenReturn("blue key");


        LockedDoor door = new LockedDoor(2, 2, mockBlueKey);

        assertEquals(TextColor.ANSI.BLUE, door.getSprite().getColor(),
                "The door's color must be the same as it's key's. In this case, it must be blue because the key's name begins with 'blue'");
    }

    @Test
    void testSetterAndGetter() {

        Item mockRedKey = Mockito.mock(Item.class);
        Mockito.when(mockRedKey.getName()).thenReturn("RED magic key");

        Item mockGreenKey = Mockito.mock(Item.class);
        Mockito.when(mockGreenKey.getName()).thenReturn("green key");

        LockedDoor door = new LockedDoor(1, 1, mockRedKey);
        assertEquals(TextColor.ANSI.RED, door.getSprite().getColor());

        door.setKey(mockGreenKey);
        assertEquals(TextColor.ANSI.GREEN, door.getSprite().getColor());
    }

    @Test
    void testOpenDoor() {
        Item mockGreenKey = Mockito.mock(Item.class);
        Mockito.when(mockGreenKey.getName()).thenReturn("green key");
        LockedDoor door = new LockedDoor(1, 1, mockGreenKey);
        assertFalse(door.isOpen());
        door.setOpened(true);
        assertTrue(door.isOpen());
    }

    @Test
    void testOpenSprite() {
        Item mockGreenKey = Mockito.mock(Item.class);
        Mockito.when(mockGreenKey.getName()).thenReturn("green key");
        LockedDoor door = new LockedDoor(1, 1, mockGreenKey);
        Sprite mockSprite = Mockito.mock(Sprite.class);
        door.setSpriteOpened(mockSprite);
        assertEquals(mockSprite, door.getSpriteOpened());
    }

    @ParameterizedTest
    @CsvSource({
            "black,   BLACK",
            "red,     RED",
            "green,   GREEN",
            "yellow,  YELLOW",
            "blue,    BLUE",
            "magenta, MAGENTA",
            "cyan,    CYAN",
            "white,   WHITE",
            "DEFAULT, DEFAULT"
    })
    void testColorFromKey(String keyColor, TextColor.ANSI expected) {
        Item mockKey = Mockito.mock(Item.class);
        Mockito.when(mockKey.getName()).thenReturn(keyColor + " key");

        LockedDoor door = new LockedDoor(2, 2, mockKey);

        assertEquals(expected, door.getSprite().getColor());
    }
}