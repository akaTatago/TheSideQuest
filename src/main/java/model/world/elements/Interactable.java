package model.world.elements;

import model.world.elements.player.PlayerCharacter;

public interface Interactable {
    void interact(PlayerCharacter player);
}