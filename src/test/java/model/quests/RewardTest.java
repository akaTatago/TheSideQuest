package model.quests;

import model.world.elements.item.Item;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class RewardTest {

    @Mock
    private Item itemMock;

    @Mock
    private Item anotherItemMock;

    @Test
    void testConstructorAndGetters() {
        // Arrange & Act
        Reward reward = new Reward(itemMock, 100);

        // Assert
        assertEquals(itemMock, reward.getItem());
        assertEquals(100, reward.getAmount());
    }

    @Test
    void testEquals() {
        // Arrange
        Reward reward1 = new Reward(itemMock, 50);
        Reward reward1Clone = new Reward(itemMock, 50); // Mesmo item (referência), mesma quantidade

        Reward rewardDiffAmount = new Reward(itemMock, 10);
        Reward rewardDiffItem = new Reward(anotherItemMock, 50);

        // Assert

        // 1. Igual a si próprio
        assertEquals(reward1, reward1);

        // 2. Igual a outro objeto com os MESMOS dados (incluindo a referência do item)
        assertEquals(reward1, reward1Clone);

        // 3. Diferente se a quantidade mudar
        assertNotEquals(reward1, rewardDiffAmount);

        // 4. Diferente se o Item mudar (mesmo que seja outro mock)
        assertNotEquals(reward1, rewardDiffItem);

        // 5. Diferente de null ou outro tipo
        assertNotEquals(reward1, null);
        assertNotEquals(reward1, "String");
    }
}