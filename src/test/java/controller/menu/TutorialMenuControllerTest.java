package controller.menu;

import controller.menus.TutorialMenuController;
import game.Game;
import model.enums.Command;
import model.menus.TutorialMenu;
import states.menus.TitleMenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class TutorialMenuControllerTest {

    private TutorialMenuController controller;

    @Mock
    private TutorialMenu tutorialMenuMock;

    @Mock
    private Game gameMock;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        controller = new TutorialMenuController(tutorialMenuMock);
    }

    @Test
    void testReturnToTitleMenuWithSelect() {
        controller.update(gameMock, Command.SELECT);

        verify(gameMock).setState(any(TitleMenuState.class));
    }

    @Test
    void testReturnToTitleMenuWithBack() {

        controller.update(gameMock, Command.BACK);

        verify(gameMock).setState(any(TitleMenuState.class));
    }

    @Test
    void testForceCloseGame() {

        controller.update(gameMock, Command.FORCE_CLOSE_GAME);

        verify(gameMock).setState(null);
    }

    @Test
    void testIgnoredCommands() {

        controller.update(gameMock, Command.UP);
        controller.update(gameMock, Command.DOWN);

        verify(gameMock, never()).setState(any());
    }
}