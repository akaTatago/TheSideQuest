package model.menus.saves;

import model.saves.SavesParser;
import java.io.IOException;

public class NewSave {
    private final StringBuilder name = new StringBuilder();

    public void addChar(char c) {
        name.append(c);
    }

    public void removeLastChar() {
        if (!name.isEmpty())
            name.deleteCharAt(name.length() - 1);
    }

    public String getName() {
        return name.toString();
    }

    public boolean isValid() {
        if (name.isEmpty()) return false;

        SavesParser savesParser = new SavesParser();

        if (!savesParser.isValid(name.toString())) return false;

        try {
            return !savesParser.listSaves().contains(name.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
