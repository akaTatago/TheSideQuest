package states.saves;

import controller.Controller;
import controller.saves.LoadSaveController;
import model.menus.saves.LoadSave;
import states.menus.SimpleMenuState;

public class LoadSaveState extends SimpleMenuState<LoadSave> {
    public LoadSaveState(LoadSave loadSave) {
        super(loadSave);
    }

    public Controller<LoadSave> getController() {
        return new LoadSaveController(getModel());
    }
}