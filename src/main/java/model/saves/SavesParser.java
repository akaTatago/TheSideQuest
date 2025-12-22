package model.saves;

import model.world.elements.Position;
import model.world.elements.item.Item;
import model.inventory.Inventory;

import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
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

    public boolean isValid(String string) {
        Save temp = new Save(string);
        return temp.isValid();
    }

    public boolean writeSave(Save save) throws IOException {
        String saveFile = save.getSaveFile();

        if (!save.isValid()) { return false; }

        makeSavesDir();

        Path savePath = SAVES_DIR.resolve(saveFile);

        try (BufferedWriter bw = Files.newBufferedWriter(savePath)) {

            bw.write("ROOM " +
                    save.getRoomID().getX() + " " +
                    save.getRoomID().getY());
            bw.newLine();

            bw.write("PLAYER " +
                    save.getPlayerPosition().getX() + " " +
                    save.getPlayerPosition().getY());
            bw.newLine();
            bw.newLine();

            bw.write("PLAYER HEALTH"); bw.newLine();
            bw.write(String.valueOf(save.getPlayerHealth())); bw.newLine();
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

            bw.write("DEAD ENEMIES");
            bw.newLine();
            for (String id : save.getDeadEnemies()) {
                bw.write(id);
                bw.newLine();
            }
            bw.newLine();

            bw.write("COLLECTED ITEMS");
            bw.newLine();
            for (String id : save.getCollectedItems()) {
                bw.write(id);
                bw.newLine();
            }

            if (save.hasActiveQuest()) {
                Save.ActiveQuestData aq = save.getActiveQuest();
                bw.write("ACTIVE QUEST"); bw.newLine();
                bw.write("Type:" + aq.type); bw.newLine();
                bw.write("Title:" + aq.title); bw.newLine();
                bw.write("Desc:" + aq.description); bw.newLine();
                bw.write("Target:" + aq.target); bw.newLine();
                bw.write("Progress:" + aq.progress); bw.newLine();
                bw.write("Owner:" + aq.ownerNPC); bw.newLine();
                bw.write("State:" + aq.state); bw.newLine();
                if (aq.rewardItem != null) {
                    bw.write("Reward:" + aq.rewardItem + "," + aq.rewardAmount); bw.newLine();
                } else {
                    bw.write("Reward:null"); bw.newLine();
                }
                bw.newLine();
            }

            bw.write("COMPLETED QUESTS"); bw.newLine();
            for (String title : save.getCompletedQuestTitles()) {
                bw.write(title); bw.newLine();
            }
            bw.newLine();

            bw.write("NPC STATES"); bw.newLine();
            for (Map.Entry<String, String> entry : save.getNpcQuestStates().entrySet()) {
                bw.write(entry.getKey() + ":" + entry.getValue());
                bw.newLine();
            }

        }

        return true;
    }

    public Save load(String saveFile) throws IOException {
        Path savePath = SAVES_DIR.resolve(saveFile);
        File file = savePath.toFile();

        Save save = new Save(saveFile);

        List<String> lines = Files.readAllLines(file.toPath());
        int i = 0;

        while (i < lines.size()) {
            String line = lines.get(i).trim();

            if (line.isBlank()) {
                i++;
                continue;
            }

            if (line.startsWith("ROOM ")) {
                String[] p = line.split(" ");
                Position roomID = new Position(
                        Integer.parseInt(p[1]),
                        Integer.parseInt(p[2])
                );
                save.setRoomID(roomID);
            }

            else if (line.equals("PLAYER HEALTH")) {
                i++;
                if (i < lines.size() && !isHeader(lines.get(i))) {
                    save.setPlayerHealth(Integer.parseInt(lines.get(i).trim()));
                    i++;
                }
                if (i < lines.size() && isHeader(lines.get(i))) i--;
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
                while (i < lines.size() && !lines.get(i).isBlank() && !isHeader(lines.get(i))) {
                    String[] parts = lines.get(i).split("->");
                    String itemName = parts[0];
                    int amount = Integer.parseInt(parts[1]);
                    save.getInventory().addItem(new Item(itemName), amount);
                    i++;
                }
                if (i < lines.size() && isHeader(lines.get(i))) i--;
            }

            else if (line.equals("OPENED DOORS")) {
                i++;
                while (i < lines.size() && !lines.get(i).isBlank() && !isHeader(lines.get(i))) {
                    String[] p = lines.get(i).split(" ");
                    save.addOpenedDoor(Integer.parseInt(p[0]), Integer.parseInt(p[1]), Integer.parseInt(p[2]), Integer.parseInt(p[3]));
                    i++;
                }
                if (i < lines.size() && isHeader(lines.get(i))) i--;
            }

            else if (line.equals("DEAD ENEMIES")) {
                i++;
                while (i < lines.size() && !lines.get(i).isBlank() && !isHeader(lines.get(i))) {
                    save.addDeadEnemy(lines.get(i).trim());
                    i++;
                }
                if (i < lines.size() && isHeader(lines.get(i))) i--;
            }

            else if (line.equals("COLLECTED ITEMS")) {
                i++;
                while (i < lines.size() && !lines.get(i).isBlank() && !isHeader(lines.get(i))) {
                    save.addCollectedItem(lines.get(i).trim());
                    i++;
                }
                if (i < lines.size() && isHeader(lines.get(i))) i--;
            }

            else if (line.equals("ACTIVE QUEST")) {
                i++;
                Save.ActiveQuestData aq = new Save.ActiveQuestData();
                boolean hasData = false;
                while (i < lines.size() && !lines.get(i).isBlank() && !isHeader(lines.get(i))) {
                    hasData = true;
                    String[] parts = lines.get(i).split(":");
                    String key = parts[0].trim();
                    String val = parts.length > 1 ? parts[1].trim() : "";

                    switch(key) {
                        case "Type": aq.type = val; break;
                        case "Title": aq.title = val; break;
                        case "Desc": aq.description = val; break;
                        case "Target": aq.target = val; break;
                        case "Progress": aq.progress = Integer.parseInt(val); break;
                        case "Owner": aq.ownerNPC = val; break;
                        case "State": aq.state = val; break;
                        case "Reward":
                            if(!val.equals("null")) {
                                String[] rew = val.split(",");
                                aq.rewardItem = rew[0];
                                aq.rewardAmount = Integer.parseInt(rew[1]);
                            }
                            break;
                    }
                    i++;
                }
                if (hasData) save.setActiveQuest(aq);
                if (i < lines.size() && isHeader(lines.get(i))) i--;
            }

            else if (line.equals("COMPLETED QUESTS")) {
                i++;
                while (i < lines.size() && !lines.get(i).isBlank() && !isHeader(lines.get(i))) {
                    save.addCompletedQuest(lines.get(i).trim());
                    i++;
                }
                if (i < lines.size() && isHeader(lines.get(i))) i--;
            }

            else if (line.equals("NPC STATES")) {
                i++;
                while (i < lines.size() && !lines.get(i).isBlank() && !isHeader(lines.get(i))) {
                    String[] parts = lines.get(i).split(":");
                    save.updateNpcState(parts[0], model.quests.QuestState.valueOf(parts[1]));
                    i++;
                }
                if (i < lines.size() && isHeader(lines.get(i))) i--;
            }

            i++;
        }

        return save;
    }

    public void delete(String saveFile) throws IOException {
        Path saveFilePath = SAVES_DIR.resolve(saveFile);
        Files.deleteIfExists(saveFilePath);
    }

    private boolean isHeader(String line) {
        String l = line.trim();
        return l.startsWith("ROOM") ||
                l.startsWith("PLAYER") ||
                l.equals("INVENTORY") ||
                l.equals("OPENED DOORS") ||
                l.equals("DEAD ENEMIES") ||
                l.equals("COLLECTED ITEMS") ||
                l.equals("ACTIVE QUEST") ||
                l.equals("COMPLETED QUESTS") ||
                l.equals("NPC STATES");
    }
}
