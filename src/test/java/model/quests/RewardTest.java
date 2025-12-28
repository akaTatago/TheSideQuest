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

        Reward reward = new Reward(itemMock, 100);

        assertEquals(itemMock, reward.getItem());
        assertEquals(100, reward.getAmount());
    }

    @Test
    void testEquals() {

        Reward reward1 = new Reward(itemMock, 50);
        Reward reward1Clone = new Reward(itemMock, 50);

        Reward rewardDiffAmount = new Reward(itemMock, 10);
        Reward rewardDiffItem = new Reward(anotherItemMock, 50);




        assertEquals(reward1, reward1);


        assertEquals(reward1, reward1Clone);


        assertNotEquals(reward1, rewardDiffAmount);


        assertNotEquals(reward1, rewardDiffItem);


        assertNotEquals(reward1, null);
        assertNotEquals(reward1, "String");
    }
}