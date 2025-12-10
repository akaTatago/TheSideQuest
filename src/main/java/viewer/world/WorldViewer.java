package viewer.world;

import model.GUI;
import model.world.World;
import viewer.Viewer;
import viewer.elements.PlayerCharacterViewer;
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
    }
}