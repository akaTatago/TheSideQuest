package model.world.elements.obstacles;

import com.googlecode.lanterna.TextColor;
import model.world.elements.item.Item;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class LockedDoorTest {

    @Test
    void testConstructor_BlueColorParsing() {

        Item mockBlueKey = Mockito.mock(Item.class);

        Mockito.when(mockBlueKey.getName()).thenReturn("blue key");


        LockedDoor door = new LockedDoor(2, 2, mockBlueKey);

        Assertions.assertEquals(TextColor.ANSI.BLUE, door.getSprite().getColor(),
                "The door's color must be the same as it's key's. In this case, it must be blue because the key's name begins with 'blue'");
    }

    @Test
    void testConstructor_RedColorParsing() {

        Item mockRedKey = Mockito.mock(Item.class);
        Mockito.when(mockRedKey.getName()).thenReturn("RED magic item");

        LockedDoor door = new LockedDoor(1, 1, mockRedKey);

        Assertions.assertEquals(TextColor.ANSI.RED, door.getSprite().getColor());
    }
}