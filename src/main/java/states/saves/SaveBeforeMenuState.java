package states.saves;

import controller.Controller;
import controller.saves.SaveBeforeMenuController;
import model.menus.saves.SaveBeforeMenu;
import states.menus.SimpleMenuState;

public class SaveBeforeMenuState extends SimpleMenuState<SaveBeforeMenu> {
    public SaveBeforeMenuState(SaveBeforeMenu saveBeforeMenu) {
        super(saveBeforeMenu);
    }

    public Controller<SaveBeforeMenu> getController() {
        return new SaveBeforeMenuController(getModel());
    }
}