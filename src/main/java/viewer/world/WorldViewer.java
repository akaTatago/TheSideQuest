package viewer.world;

import model.GUI;
import model.elements.SwordAttack;
import model.world.World;
import viewer.Viewer;
import viewer.elements.PlayerCharacterViewer;
import viewer.elements.SwordAttackViewer;
import viewer.world.RoomViewer;

public class WorldViewer extends Viewer<World> {
    public WorldViewer(World world) {
        super(world);
    }

    @Override
    public void drawElements(GUI gui) {
        var graphics = gui.getScreen().newTextGraphics();

        RoomViewer roomViewer = new RoomViewer(getModel().getCurrentRoom());
        roomViewer.draw(graphics);

        PlayerCharacterViewer playerViewer = new PlayerCharacterViewer();
        playerViewer.draw(getModel().getPlayer(), graphics);

        SwordAttack attack = getModel().getCurrentAttack();
        if (attack != null) {
            SwordAttackViewer attackViewer = new SwordAttackViewer();
            attackViewer.draw(attack, getModel().getPlayer(), graphics);
        }
    }
}