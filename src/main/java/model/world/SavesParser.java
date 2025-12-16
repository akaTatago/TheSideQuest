package model.world;

import model.Position;
import model.Save;
import model.elements.Item;
import model.inventory.Inventory;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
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
        Save temp = new Save(string);
        return !temp.isValid();
    }

    public boolean isValid(String string) {
        Save temp = new Save(string);
        return temp.isValid();
    }

//    private boolean newSave(String saveName, String data) throws IOException {
//        if (hasSpecialChars(saveName)) { return false; }
//
//        makeSavesDir();
//
//        if (!saveName.endsWith(".save")) {
//            saveName += ".save";
//        }
//
//        Path saveFile = SAVES_DIR.resolve(saveName);
//        Files.writeString(saveFile, data,
//                StandardOpenOption.CREATE,
//                StandardOpenOption.TRUNCATE_EXISTING);
//        return true;
//    }

    public boolean newSave(Save save) throws IOException {
        String saveName = save.getSaveFile();

        if (hasSpecialChars(saveName)) { return false; }

        makeSavesDir();

        if (!saveName.endsWith(".save")) {
            saveName += ".save";
        }

        Path savePath = SAVES_DIR.resolve(saveName);
        File file = savePath.toFile();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {

            bw.write("ROOM " +
                    save.getRoomID().getX() + " " +
                    save.getRoomID().getY());
            bw.newLine();

            bw.write("PLAYER " +
                    save.getPlayerPosition().getX() + " " +
                    save.getPlayerPosition().getY());
            bw.newLine();
            bw.newLine();

            bw.write("INVENTORY");
            bw.newLine();
            for (AbstractMap.SimpleEntry<String, Integer> item : save.getInventory().enumerateItems()) {
                bw.write(item.getKey() + "->" + item.getValue());
                bw.newLine();
            }

            bw.newLine();
            bw.write("OPENED DOORS");
            bw.newLine();

            for (List<Integer> door : save.getOpenedDoors()) {
                bw.write(
                        door.get(0) + " " +
                            door.get(1) + " " +
                            door.get(2) + " " +
                            door.get(3)
                );
                bw.newLine();
            }


        }

        return true;
    }

    public Save load(String saveName) throws IOException {
        if (!saveName.endsWith(".save")) {
            saveName += ".save";
        }

        Path savePath = SAVES_DIR.resolve(saveName);
        File file = savePath.toFile();

        Save save = new Save(saveName);

        List<String> lines = Files.readAllLines(file.toPath());
        int i = 0;

        while (i < lines.size()) {
            String line = lines.get(i).trim();

            if (line.startsWith("ROOM ")) {
                String[] p = line.split(" ");
                Position roomID = new Position(
                        Integer.parseInt(p[1]),
                        Integer.parseInt(p[2])
                );
                save.setRoomID(roomID);
            }

            else if (line.startsWith("PLAYER ")) {
                String[] p = line.split(" ");
                Position playerPosition = new Position(
                        Integer.parseInt(p[1]),
                        Integer.parseInt(p[2])
                );
                save.setPlayerPosition(playerPosition);
            }

            else if (line.equals("INVENTORY")) {
                i++;
                Inventory inventory = new Inventory();
                while (i < lines.size() && !lines.get(i).isBlank()) {
                    String[] parts = lines.get(i).split("->");
                    String itemName = parts[0];
                    int amount = Integer.parseInt(parts[1]);
                    inventory.addItem(new Item(itemName), amount);
                    i++;
                }
                save.setInventory(inventory);
            }

            else if (line.equals("OPENED DOORS")) {
                i++;

                while (i < lines.size() && !lines.get(i).isBlank()) {
                    String[] p = lines.get(i).split(" ");
                    save.addOpenedDoor(Integer.parseInt(p[0]), Integer.parseInt(p[1]), Integer.parseInt(p[2]), Integer.parseInt(p[3]));

                    i++;
                }
            }

            // fixme quests

            i++;
        }

        return save;
    }

    public void delete(String saveName) throws IOException {
        if (!saveName.endsWith(".save")) {
            saveName += ".save";
        }

        Path saveFile = SAVES_DIR.resolve(saveName);
        Files.deleteIfExists(saveFile);
    }
}
