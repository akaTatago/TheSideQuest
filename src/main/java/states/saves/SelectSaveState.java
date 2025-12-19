package states.saves;

import controller.Controller;
import controller.saves.SelectSaveController;
import model.menus.saves.SelectSave;
import states.menus.SimpleMenuState;

public class SelectSaveState extends SimpleMenuState<SelectSave> {
    public SelectSaveState(SelectSave selectSave) {
        super(selectSave);
    }

    public Controller<SelectSave> getController() {
        return new SelectSaveController(getModel());
    }
}