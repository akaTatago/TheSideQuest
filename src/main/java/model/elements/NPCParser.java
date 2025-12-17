package model.elements;

import model.Position;
import model.quests.FindQuest;
import model.quests.Quest;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class NPCParser {
    private BufferedReader bufferedReader;

    public static class NPCData {
        public Position roomID;
        public NPC npc;

        public NPCData(Position roomID, NPC npc) {
            this.roomID = roomID;
            this.npc = npc;
        }
    }

    private List<NPCData> npcList;

    public NPCParser(String fileName) {
        try {
            InputStream inputStream = getClass().getResourceAsStream(fileName);
            bufferedReader = new BufferedReader(new InputStreamReader(Objects.requireNonNull(inputStream)));
            this.npcList = new ArrayList<>();
        } catch (Exception e) {
            throw new RuntimeException("READING FILE ERROR");
        }
    }

    public List<NPCData> parse() throws IOException {
        String line;
        while ((line = bufferedReader.readLine()) != null) {
            String[] data = line.split(":");

            String[] roomStr = data[0].split(",");
            Position roomID = new Position(Integer.parseInt(roomStr[0]), Integer.parseInt(roomStr[1]));

            String name = data[1];

            String[] posStr = data[2].split(",");
            int x = Integer.parseInt(posStr[0]);
            int y = Integer.parseInt(posStr[1]);

            Quest quest = null;
            if (data.length > 3) {
                String questType = data[3];
                String questDesc = data[4];

                if (questType.equals("Quest")) {
                    quest = new Quest(questDesc, 1, 0);
                }
                else if (questType.equals("FindQuest") && data.length > 5) {
                    String targetItem = data[5];
                    quest = new FindQuest(questDesc, 1, 0, new Item(targetItem));
                }
            }

            NPC npc = NPCFactory.createNPC(x, y, name, quest);

            npcList.add(new NPCData(roomID, npc));
        }
        return npcList;
    }
}