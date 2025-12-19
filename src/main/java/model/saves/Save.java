package model.saves;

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

    public Save(String saveFile) {
        if (!saveFile.contains(".save")) this.saveFile = saveFile + ".save";
        else this.saveFile = saveFile;

        saveName = saveFile.replace(".save", "");

        roomID = new Position(0, 0);
        playerPosition = new Position(-1, -1);
        inventory = new Inventory();
        openedDoors = new ArrayList<>();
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

    public void setOpenedDoors(List<List<Integer>> openedDoors) {
        this.openedDoors = openedDoors;
    }
}