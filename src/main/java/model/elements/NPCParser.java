package model.elements;

import model.Position;
import model.quests.FindQuest;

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

            if (data.length >= 3) {
                String type = data[2];
                String description = data[3];
                int goal = Integer.parseInt(data[4]);
                int currentState = Integer.parseInt(data[5]);

                if (type.equals("FindQuest")) {
                    String itemName = data[5];
                    Item item = new Item(itemName);
                    FindQuest findQuest = new FindQuest(description, goal, currentState, item);
                    NPCs.add(new NPC(x, y, name, findQuest));
                } else if (type.equals("HuntQuest")) {
                    String info = data[5];
                    //fixme add huntquest
                }
            } else {
                NPCs.add(new NPC(x, y, name));
            }

        }
    }

    public List<NPC> getNPCs() {
        return this.NPCs;
    }
}
