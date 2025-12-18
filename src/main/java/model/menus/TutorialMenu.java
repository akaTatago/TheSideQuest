package model.menus;

import com.googlecode.lanterna.TextColor;
import model.OptionButton;

import java.util.Arrays;
import java.util.List;

public class TutorialMenu extends Menu {
    private final List<String> instructions;

    public TutorialMenu() {
        super(Arrays.asList(
                " _____ _   _ _____ ___________ _____  ___   _     ",
                "|_   _| | | |_   _|  _  | ___ \\_   _|/ _ \\ | |    ",
                "  | | | | | | | | | | | | |_/ / | | / /_\\ \\| |    ",
                "  | | | | | | | | | | | |    /  | | |  _  || |    ",
                "  | | | |_| | | | \\ \\_/ / |\\ \\ _| |_| | | || |____",
                "  \\_/  \\___/  \\_/  \\___/\\_| \\_|\\___/\\_| |_/\\_____/"));

        this.instructions = Arrays.asList(
                "How to Play:",
                "",
                "1. Move with ARROW KEYS or WASD.",
                "",
                "2. Press 'Z' to Attack the Enemies.",
                "",
                "3. To open doors, walk in their direction ",
                "with the key in the inventory.",
                "",
                "4. Press 'X' or SHIFT to Interact with NPC.",
                "",
                "5. Press 'I' or 'V' for Inventory.",
                "",
                "6. Press 'B' or 'J' for Quests.",
                "",
                "7. Press 'C' or ESC to Pause.",
                "",
                "8. Press 'Q' to Quit.",
                "",
                "Good Luck!"
        );

        // Botão para sair
        this.options = Arrays.asList(
                new OptionButton("EXIT", TextColor.ANSI.WHITE, TextColor.ANSI.GREEN)
        );
        this.setSelectedButton(0);
    }

    public List<String> getInstructions() {
        return instructions;
    }
}