package model.elements;

import model.Position;
import model.elements.Item;
import model.elements.obstacles.LockedDoor;
import model.elements.Enemy;
import model.elements.EnemyFactory;
import model.elements.NPC;
import model.elements.NPCFactory;
import model.elements.obstacles.Wall;
import model.elements.obstacles.Water;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class NPCParser {
    private BufferedReader bufferedReader;
    private List<NPC> NPCs;

    public NPCParser(String fileName) throws IOException {
        InputStream inputStream = getClass().getResourceAsStream(fileName);
        bufferedReader = new BufferedReader(new InputStreamReader(Objects.requireNonNull(inputStream)));
        this.NPCs = new ArrayList<>();
    }

    public void parseRooms() throws IOException {
        String line;

        while( (line = bufferedReader.readLine()) != null)
        {
            if (line.isEmpty()) continue;

            String[] data = line.split(":");
            String name = data[0];

            String[] StrXY = data[1].split(",");
            int x = Integer.parseInt(StrXY[0]);
            int y = Integer.parseInt(StrXY[1]);
            Position position = new Position(x, y);

            String type = data[2];
            String description = data[3];
            int goal = Integer.parseInt(data[4]);
            int currentState = Integer.parseInt(data[5]);

            if (type.equals("FindQuest")) {
                String itemName = data[5];
            } else if (type.equals("HuntQuest")) {
                String info = data[5];
            }

        }
    }

    public List<NPC> getNPCs() {
        return this.NPCs;
    }
}
