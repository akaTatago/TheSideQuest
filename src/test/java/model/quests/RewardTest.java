package model.quests;

import model.world.elements.item.Item;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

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


        assertEquals(reward1, reward1Clone);


        assertNotEquals(reward1, rewardDiffAmount);


        assertNotEquals(reward1, rewardDiffItem);


        assertNotEquals(null, reward1);
        assertNotEquals("String", reward1);
    }

    @Test
    void testToStringWithNullItemOrZeroAmount() {
        Reward rewardNullItem = new Reward(null, 10);
        assertEquals("", rewardNullItem.toString());

        Reward rewardZeroAmount = new Reward(itemMock, 0);
        assertEquals("", rewardZeroAmount.toString());

        when(itemMock.getName()).thenReturn("Gold");
        Reward rewardNormal = new Reward(itemMock, 5);
        assertEquals("5 Gold", rewardNormal.toString());
    }

    @Test
    void testEqualsWithDifferentCases() {
        Reward reward = new Reward(itemMock, 100);

        assertTrue(reward.equals(reward));

        assertFalse(reward.equals(null));

        assertFalse(reward.equals("string"));

        Reward diffItem = new Reward(anotherItemMock, 100);
        assertFalse(reward.equals(diffItem));

        Reward diffAmount = new Reward(itemMock, 10);
        assertFalse(reward.equals(diffAmount));

        Reward identical = new Reward(itemMock, 100);
        assertTrue(reward.equals(identical));
    }

}