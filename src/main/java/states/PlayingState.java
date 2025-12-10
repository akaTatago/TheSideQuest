package states;

import controller.Controller;
import controller.WorldController;
import model.world.World;
import viewer.Viewer;
import viewer.world.WorldViewer;

public class PlayingState extends State<World>{
    public PlayingState(World world) {
        super(world);
    }

    @Override
    public Viewer<World> getViewer() {
        return new WorldViewer(getModel());
    }

    @Override
    public Controller<World> getController() {
        return new WorldController(getModel());
    }
}