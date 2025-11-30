package model.elements;

import model.quests.Quest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NPCTest {
    private NPC npc;

    @BeforeEach
    void setup() {
        npc = new NPC(10, 10, "Robin");
    }

    @Test
    void testGetAndSetName() {
        String name = "Batman";
        npc.setName(name);
        assertEquals(name, npc.getName());
    }

    @Test
    void testGetAndSetQuest() {
        Quest quest = new Quest("Defeat JOKER", 0, 0);
        npc.setQuest(quest);
        assertEquals(quest, npc.getQuest());
    }

    @Test
    void testOtherContructer() {
        Quest quest = new Quest("Defeat JOKER", 0, 0);
        npc = new NPC(10, 10, "Robin", quest);
        assertEquals(quest, npc.getQuest());
    }

//    @Test
//    void testDraw() {
//        // Preparar sprite para teste
//        player.getSprite().setBold(true);
//        player.getSprite().setItalic(true);
//        player.getSprite().setColor(null); // pode ser TextColor.ANSI.WHITE
//
//        player.draw(graphics);
//
//        // Verifica chamadas ao graphics
//        verify(graphics, times(1)).setForegroundColor(player.getSprite().getColor());
//        verify(graphics, times(1)).enableModifiers(SGR.BOLD);
//        verify(graphics, times(1)).enableModifiers(SGR.ITALIC);
//        verify(graphics, times(1)).putString(new TerminalPosition(player.getPosition().getX(), player.getPosition().getY()), player.getSprite().getSymbol());
//        verify(graphics, times(1)).clearModifiers();
//    }
}

