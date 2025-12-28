package model.world.elements.player;

import model.quests.Quest;
import model.world.elements.Sprite;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import com.googlecode.lanterna.TextColor;

class PlayerCharacterTest {

    private PlayerCharacter player;

    @BeforeEach
    void setUp() {

        player = new PlayerCharacter(10, 10);
    }

    @Test
    void testInitialization() {

        Assertions.assertEquals(10, player.getPosition().getX());
        Assertions.assertEquals(10, player.getPosition().getY());
        Assertions.assertEquals(5, player.getHealth(), "A vida inicial deve ser 5");
        Assertions.assertEquals(0, player.getAttackCooldown(), "Cooldown inicial deve ser 0");
        Assertions.assertTrue(player.canAttack(), "Deve poder atacar logo no início");


        Assertions.assertNotNull(player.getInventory(), "O inventário não pode ser null");
        Assertions.assertNotNull(player.getCompletedQuests(), "Lista de quests completas não pode ser null");


        Sprite sprite = player.getSprite();
        Assertions.assertNotNull(sprite);


        TextColor expectedColor = TextColor.Factory.fromString("#000000");
        Assertions.assertEquals(expectedColor, sprite.getColor(), "A cor do sprite deve ser preto (#000000)");
    }

    @Test
    void testHealthLogic() {

        player.decreaseHealth(2);


        Assertions.assertEquals(3, player.getHealth());


        player.decreaseHealth(10);


        Assertions.assertEquals(0, player.getHealth(), "A vida não deve ser negativa");


        player.heal(5);


        Assertions.assertEquals(5, player.getHealth());
    }

    @Test
    void testAttackCooldownLogic() {

        player.setAttackCooldown(2);
        Assertions.assertFalse(player.canAttack(), "Não deve atacar se cooldown > 0");


        player.decreaseCooldown();
        Assertions.assertEquals(1, player.getAttackCooldown());
        Assertions.assertFalse(player.canAttack());


        player.decreaseCooldown();
        Assertions.assertEquals(0, player.getAttackCooldown());
        Assertions.assertTrue(player.canAttack(), "Deve poder atacar quando cooldown chega a 0");


        player.decreaseCooldown();
        Assertions.assertEquals(0, player.getAttackCooldown(), "Cooldown não deve ser negativo");
    }

    @Test
    void testQuestManagement() {

        Quest mockQuest = Mockito.mock(Quest.class);


        player.setActiveQuest(mockQuest);


        Assertions.assertEquals(mockQuest, player.getActiveQuest());


        player.getCompletedQuests().add(mockQuest);


        Assertions.assertEquals(1, player.getCompletedQuests().size());
        Assertions.assertEquals(mockQuest, player.getCompletedQuests().get(0));
    }
}