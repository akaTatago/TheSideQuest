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
        // Inicializa um novo jogador na posição (10, 10) antes de cada teste
        player = new PlayerCharacter(10, 10);
    }

    @Test
    void testInitialization() {
        // Assert - Verifica valores iniciais
        Assertions.assertEquals(10, player.getPosition().getX());
        Assertions.assertEquals(10, player.getPosition().getY());
        Assertions.assertEquals(5, player.getHealth(), "A vida inicial deve ser 5");
        Assertions.assertEquals(0, player.getAttackCooldown(), "Cooldown inicial deve ser 0");
        Assertions.assertTrue(player.canAttack(), "Deve poder atacar logo no início");

        // Verifica se o inventário e listas foram criados
        Assertions.assertNotNull(player.getInventory(), "O inventário não pode ser null");
        Assertions.assertNotNull(player.getCompletedQuests(), "Lista de quests completas não pode ser null");

        // --- CORREÇÃO AQUI ---
        Sprite sprite = player.getSprite();
        Assertions.assertNotNull(sprite);

        // Criamos a cor esperada (Preto) usando a fábrica do Lanterna e comparamos os objetos
        TextColor expectedColor = TextColor.Factory.fromString("#000000");
        Assertions.assertEquals(expectedColor, sprite.getColor(), "A cor do sprite deve ser preto (#000000)");
    }

    @Test
    void testHealthLogic() {
        // Act - Receber Dano
        player.decreaseHealth(2);

        // Assert - 5 - 2 = 3
        Assertions.assertEquals(3, player.getHealth());

        // Act - Receber Dano Fatal
        player.decreaseHealth(10);

        // Assert - Não deve ir abaixo de 0
        Assertions.assertEquals(0, player.getHealth(), "A vida não deve ser negativa");

        // Act - Curar
        player.heal(5);

        // Assert - 0 + 5 = 5
        Assertions.assertEquals(5, player.getHealth());
    }

    @Test
    void testAttackCooldownLogic() {
        // 1. Definir cooldown
        player.setAttackCooldown(2);
        Assertions.assertFalse(player.canAttack(), "Não deve atacar se cooldown > 0");

        // 2. Diminuir cooldown (2 -> 1)
        player.decreaseCooldown();
        Assertions.assertEquals(1, player.getAttackCooldown());
        Assertions.assertFalse(player.canAttack());

        // 3. Diminuir cooldown (1 -> 0)
        player.decreaseCooldown();
        Assertions.assertEquals(0, player.getAttackCooldown());
        Assertions.assertTrue(player.canAttack(), "Deve poder atacar quando cooldown chega a 0");

        // 4. Diminuir cooldown quando já é 0 (não deve ir para negativo)
        player.decreaseCooldown();
        Assertions.assertEquals(0, player.getAttackCooldown(), "Cooldown não deve ser negativo");
    }

    @Test
    void testQuestManagement() {
        // Arrange
        Quest mockQuest = Mockito.mock(Quest.class);

        // Act - Definir Quest Ativa
        player.setActiveQuest(mockQuest);

        // Assert
        Assertions.assertEquals(mockQuest, player.getActiveQuest());

        // Act - Adicionar às completas (simulação, já que o método add não está na classe PlayerCharacter explicitamente
        // mas a lista é acessível via getCompletedQuests().add() se a lista for mutável)
        player.getCompletedQuests().add(mockQuest);

        // Assert
        Assertions.assertEquals(1, player.getCompletedQuests().size());
        Assertions.assertEquals(mockQuest, player.getCompletedQuests().get(0));
    }
}