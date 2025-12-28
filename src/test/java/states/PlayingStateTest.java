package states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import game.GUI;
import model.enums.Command;
import model.world.World;
import model.world.elements.player.PlayerCharacter;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.Mockito;

import static org.mockito.Mockito.*;

class PlayingStateTest {

    private PlayingState playingState;
    private World mockWorld;
    private GUI mockGUI;
    private PlayerCharacter mockPlayer;

    @BeforeEach
    void setUp() {
        mockWorld = mock(World.class);
        mockGUI = mock(GUI.class);
        mockPlayer = mock(PlayerCharacter.class);

        // O PlayingState precisa de aceder ao Player e à sua vida para criar a InfoBar
        when(mockWorld.getPlayer()).thenReturn(mockPlayer);
        when(mockPlayer.getHealth()).thenReturn(100);

        // Mock das dimensões da GUI para o InfoBarViewer
        when(mockGUI.getRows()).thenReturn(30);
        when(mockGUI.getColumns()).thenReturn(80);

        playingState = new PlayingState(mockWorld, mockGUI);
    }

    @Test
    void testGetCommand_MovementArrows() {
        Assertions.assertEquals(Command.UP, playingState.getCommand(new KeyStroke(KeyType.ArrowUp)));
        Assertions.assertEquals(Command.DOWN, playingState.getCommand(new KeyStroke(KeyType.ArrowDown)));
        Assertions.assertEquals(Command.LEFT, playingState.getCommand(new KeyStroke(KeyType.ArrowLeft)));
        Assertions.assertEquals(Command.RIGHT, playingState.getCommand(new KeyStroke(KeyType.ArrowRight)));
    }

    @Test
    void testGetCommand_MovementWASD() {
        Assertions.assertEquals(Command.UP, playingState.getCommand(new KeyStroke('w', false, false)));
        Assertions.assertEquals(Command.DOWN, playingState.getCommand(new KeyStroke('s', false, false)));
        Assertions.assertEquals(Command.LEFT, playingState.getCommand(new KeyStroke('a', false, false)));
        Assertions.assertEquals(Command.RIGHT, playingState.getCommand(new KeyStroke('d', false, false)));
    }

    @Test
    void testGetCommand_Actions() {
        // Ataque e Interação
        Assertions.assertEquals(Command.ATTACK, playingState.getCommand(new KeyStroke('z', false, false)));
        Assertions.assertEquals(Command.INTERACT, playingState.getCommand(new KeyStroke('x', false, false)));

        // Inventário (duas teclas possíveis)
        Assertions.assertEquals(Command.INVENTORY, playingState.getCommand(new KeyStroke('i', false, false)));
        Assertions.assertEquals(Command.INVENTORY, playingState.getCommand(new KeyStroke('v', false, false)));
    }

    @Test
    void testGetCommand_Quests() {
        Assertions.assertEquals(Command.QUESTS, playingState.getCommand(new KeyStroke('b', false, false)));
        Assertions.assertEquals(Command.QUESTS, playingState.getCommand(new KeyStroke('j', false, false)));
    }

    @Test
    void testGetCommand_PauseAndBack() {
        // 'c' ou 'Escape' deve pausar
        Assertions.assertEquals(Command.PAUSE, playingState.getCommand(new KeyStroke('c', false, false)));
        Assertions.assertEquals(Command.PAUSE, playingState.getCommand(new KeyStroke(KeyType.Escape)));
    }

    @Test
    void testGetCommand_ShiftInteract() {
        // 1. Criamos um mock da classe KeyStroke do Lanterna
        KeyStroke mockKey = Mockito.mock(KeyStroke.class);

        // 2. Simulamos que o tipo de tecla é um Character (ex: 'p')
        Mockito.when(mockKey.getKeyType()).thenReturn(KeyType.Character);
        Mockito.when(mockKey.getCharacter()).thenReturn('p');

        // 3. Forçamos o isShiftDown() a retornar true
        Mockito.when(mockKey.isShiftDown()).thenReturn(true);

        // 4. Executamos o método do teu PlayingState
        Command result = playingState.getCommand(mockKey);

        // 5. Verificamos se ele priorizou o Shift e retornou INTERACT
        Assertions.assertEquals(Command.INTERACT, result,
                "Quando o Shift está pressionado, deve retornar INTERACT independentemente da tecla.");
    }

    @Test
    void testGetCommand_Inheritance() {
        // Verifica se ainda apanha os comandos da classe pai (State)
        // 'q' deve fechar o jogo
        Assertions.assertEquals(Command.CLOSE_GAME, playingState.getCommand(new KeyStroke('q', false, false)));
    }
}