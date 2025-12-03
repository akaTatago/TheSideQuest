package states;

import controller.Controller;
import controller.TitleMenuController;
import model.TitleMenu;
import viewer.TitleMenuViewer;
import viewer.Viewer;

public class TitleMenuState extends State<TitleMenu>{
    public TitleMenuState(TitleMenu titleMenu) {
        super(titleMenu);
    };

    public Viewer<TitleMenu> getViewer() {
        return new TitleMenuViewer((TitleMenu) getModel());
    }
    public Controller<TitleMenu> getController() {return new TitleMenuController((TitleMenu) getModel());}
}
