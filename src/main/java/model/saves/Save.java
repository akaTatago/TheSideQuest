package model.saves;

import model.quests.QuestState;
import model.world.elements.Position;
import model.inventory.Inventory;

import java.util.*;

public class Save {
    private Position roomID;
    private Position playerPosition;
    private String saveFile;
    private String saveName;
    private Inventory inventory;
    private List<List<Integer>> openedDoors;
    // (roomX roomY posX posY) -> has a lockedDoor that was opened
    private Set<String> deadEnemies;
    private Map<String, String> npcQuestStates;
    private Set<String> collectedGroundItems;
    private int playerHealth;
    private List<String> completedQuestTitles;
    private ActiveQuestData activeQuest;

    public static class ActiveQuestData {
        public String type;
        public String title;
        public String description;
        public String target;
        public int progress;
        public String ownerNPC;
        public String rewardItem;
        public int rewardAmount;
        public String state;
    }

    public Save(String saveFile) {
        if (!saveFile.contains(".save")) this.saveFile = saveFile + ".save";
        else this.saveFile = saveFile;

        saveName = saveFile.replace(".save", "");

        roomID = new Position(0, 0);
        playerPosition = new Position(-1, -1);
        inventory = new Inventory();
        openedDoors = new ArrayList<>();
        deadEnemies = new HashSet<>();
        npcQuestStates = new HashMap<>();
        collectedGroundItems = new HashSet<>();
        this.playerHealth = 5;
        this.npcQuestStates = new HashMap<>();
        this.completedQuestTitles = new ArrayList<>();
        this.activeQuest = null;
    }

    public void setSaveFile(String saveFile) {
        if (!saveFile.contains(".save")) this.saveFile = saveFile + ".save";
        else this.saveFile = saveFile;

        saveName = saveFile.replace(".save", "");
    }

    public boolean isEmpty() {
        return playerPosition.equals(new Position(-1, -1));
    }

    public boolean isValid(String name) {
        // Cannot be empty
        if (name.isEmpty()) return false;

        // Has to start with a letter or digit
        if (!Character.isLetterOrDigit(name.toCharArray()[0])) return false;

        // Cannot contain special characters, besides '_' and '-'
        for (char c : name.toCharArray())
            if (!(Character.isLetterOrDigit(c) || c == '_' || c == '-'))
                return false;
        return true;
    }

    public boolean isValid() {
        String temp = saveFile;
        if (temp.contains(".save"))
            temp = temp.replace(".save", "");
        return isValid(temp);
    }

    public String getSaveFile() {
        return saveFile;
    }

    public String getSaveName() {
        return saveName;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    public Position getPlayerPosition() {
        return playerPosition;
    }

    public void setPlayerPosition(Position playerPosition) {
        this.playerPosition = playerPosition;
    }

    public Position getRoomID() {
        return roomID;
    }

    public void setRoomID(Position roomID) {
        this.roomID = roomID;
    }

    public void addOpenedDoor(int roomX, int roomY, int posX, int posY) {
        // fixme add checks?
        List<Integer> door = Arrays.asList(roomX, roomY, posX, posY);
        openedDoors.add(door);
    }

    public List<List<Integer>> getOpenedDoors() {
        return openedDoors;
    }

    public Set<String> getDeadEnemies() { return deadEnemies; }
    public void addDeadEnemy(String enemyId) { this.deadEnemies.add(enemyId); }

    public Map<String, String> getNpcQuestStates() { return npcQuestStates; }
    public void setNpcQuestState(String npcName, QuestState state) {
        this.npcQuestStates.put(npcName, state.toString());
    }
    public void setNpcQuestStates(Map<String, String> states) { this.npcQuestStates = states; }

    public Set<String> getCollectedItems() { return collectedGroundItems; }
    public void addCollectedItem(String itemId) { this.collectedGroundItems.add(itemId); }

    public void setOpenedDoors(List<List<Integer>> openedDoors) {
        this.openedDoors = openedDoors;
    }

    public int getPlayerHealth() { return playerHealth; }
    public void setPlayerHealth(int playerHealth) { this.playerHealth = playerHealth; }

    public void updateNpcState(String npcName, QuestState state) {
        this.npcQuestStates.put(npcName, state.toString());
    }

    public List<String> getCompletedQuestTitles() { return completedQuestTitles; }
    public void addCompletedQuest(String title) {
        if (!completedQuestTitles.contains(title)) completedQuestTitles.add(title);
    }

    public ActiveQuestData getActiveQuest() { return activeQuest; }
    public void setActiveQuest(ActiveQuestData activeQuest) { this.activeQuest = activeQuest; }
    public boolean hasActiveQuest() { return activeQuest != null; }
}