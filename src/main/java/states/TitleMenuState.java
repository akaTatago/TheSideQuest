package states;

import model.Menu;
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
}
