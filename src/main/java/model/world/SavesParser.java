package model.world;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class SavesParser {
    // Saves folder location
    private final Path SAVES_DIR;
    private List<String> saves;

    public SavesParser() {
        SAVES_DIR = Paths.get("Saves");
        saves = new ArrayList<>();


    }

    // Create Saves folder (if it doesn't exist)
    private void makeSavesDir() throws IOException {
        Files.createDirectories(SAVES_DIR);
    }

    public List<String> listSaves() throws IOException {
        makeSavesDir();

        // List all regular files that end with .save (sorted)
        try (Stream<Path> files = Files.list(SAVES_DIR)) {
            saves = files
                    .filter(Files::isRegularFile)
                    .filter(p -> p.toString().endsWith(".save"))
                    .map(p -> p.getFileName().toString())
                    .sorted()
                    .toList();
        }

        return saves;
    }

    public boolean hasSaves() {
        try { listSaves(); } catch (IOException e) { throw new RuntimeException(e); }
        return !saves.isEmpty();
    }

    private boolean hasSpecialChars(String string) {
        for (char c : string.toCharArray())
            if (!(Character.isLetterOrDigit(c) || c == '_' || c == '-'))
                return true;
        return false;
    }

    public boolean save(String saveName, String data) throws IOException {
        if (hasSpecialChars(saveName)) { return false; }

        makeSavesDir();

        if (!saveName.endsWith(".save")) {
            saveName += ".save";
        }

        Path saveFile = SAVES_DIR.resolve(saveName);
        Files.writeString(saveFile, data,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING);
        return true;
    }

    public String load(String saveName) throws IOException {
        if (!saveName.endsWith(".save")) {
            saveName += ".save";
        }

        Path saveFile = SAVES_DIR.resolve(saveName);
        return Files.readString(saveFile);
    }

    public void delete(String saveName) throws IOException {
        if (!saveName.endsWith(".save")) {
            saveName += ".save";
        }

        Path saveFile = SAVES_DIR.resolve(saveName);
        Files.deleteIfExists(saveFile);
    }
}
