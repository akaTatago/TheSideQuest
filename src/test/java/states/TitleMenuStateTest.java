package states;

import model.menus.TitleMenu;
import org.junit.jupiter.api.Test;
import viewer.menus.TitleMenuViewer;
import viewer.Viewer;

import static org.junit.jupiter.api.Assertions.*;

class TitleMenuStateTest {

    @Test
    void testGetModel() {
        TitleMenu menu = new TitleMenu();
        TitleMenuState state = new TitleMenuState(menu);

        assertEquals(menu, state.getModel());
    }

    @Test
    void testGetViewer() {
        TitleMenu menu = new TitleMenu();
        TitleMenuState state = new TitleMenuState(menu);

        Viewer<TitleMenu> viewer = state.getViewer();

        assertNotNull(viewer);
        assertInstanceOf(TitleMenuViewer.class, viewer);
    }
}
