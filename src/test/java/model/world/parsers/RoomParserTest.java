package model.world.parsers;

import model.saves.Save;
import model.world.Room;
import model.world.elements.Position;
import model.world.elements.item.Item;
import model.world.elements.enemy.Enemy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RoomParserTest {
    private RoomParser parser;
    private Room[][] rooms;
    private final int WIDTH = 120;
    private final int HEIGHT = 40;

    @Mock
    private Save saveMock;

    @BeforeEach
    void setUp() throws IOException {
        MockitoAnnotations.openMocks(this);
        rooms = new Room[1][1];

        // Mocks necessários para o parser não falhar nos 'if(!save...)'
        when(saveMock.getCollectedItems()).thenReturn(new HashSet<>());
        when(saveMock.getDeadEnemies()).thenReturn(new HashSet<>());
        when(saveMock.getOpenedDoors()).thenReturn(new ArrayList<>());

        parser = new RoomParser("/Rooms/rooms.txt", rooms, WIDTH, HEIGHT, saveMock);
    }

    @Test
    void testParseLargeRoomWithEnemiesAndItems() throws IOException {
        parser.parseRooms();

        Room room = rooms[0][0];
        assertNotNull(room, "A sala deve ser carregada.");

        // 1. Verificar a Magenta Key (K)
        Item keyItem = room.getItems().stream()
                .filter(i -> i.getName().equals("magenta key"))
                .findFirst()
                .orElse(null);
        assertNotNull(keyItem, "A chave 'K' definida no extra deve ser encontrada.");
        assertEquals("#FF00FF", keyItem.getSprite().getColor());

        // 2. Verificar Zombies (Z)
        // O teu mapa tem vários 'Z'
        long zombieCount = room.getEnemies().size();
        assertTrue(zombieCount > 0, "Devem ter sido carregados zombies do mapa.");

        // 3. Verificar se as paredes foram carregadas até ao fim
        // O ID da sala só é definido no 'end room', se chegar aqui o parse foi completo
        assertEquals(new Position(0, 0), room.getRoomID());
    }
}