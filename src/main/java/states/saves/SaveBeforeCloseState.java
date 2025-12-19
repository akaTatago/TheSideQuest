package states.saves;

import controller.Controller;
import controller.saves.SaveBeforeCloseController;
import model.menus.saves.SaveBeforeClose;
import states.menus.SimpleMenuState;

public class SaveBeforeCloseState extends SimpleMenuState<SaveBeforeClose> {
    public SaveBeforeCloseState(SaveBeforeClose saveBeforeClose) {
        super(saveBeforeClose);
    }

    public Controller<SaveBeforeClose> getController() {
        return new SaveBeforeCloseController(getModel());
    }
}