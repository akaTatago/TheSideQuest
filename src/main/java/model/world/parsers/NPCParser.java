package model.world.parsers;

import model.saves.Save;
import model.world.elements.Position;
import model.world.elements.Sprite;
import model.world.elements.enemy.EnemyType;
import model.world.elements.item.Item;
import model.world.elements.npc.NPC;
import model.world.elements.npc.NPCFactory;
import model.quests.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class NPCParser {
    private BufferedReader bufferedReader;
    private List<NPCData> npcList;
    private Save save;

    public static class NPCData {
        public Position roomID;
        public NPC npc;

        public NPCData(Position roomID, NPC npc) {
            this.roomID = roomID;
            this.npc = npc;
        }
    }

    public NPCParser(String fileName, Save save) {
        try {
            InputStream inputStream = getClass().getResourceAsStream(fileName);
            bufferedReader = new BufferedReader(new InputStreamReader(Objects.requireNonNull(inputStream)));
            this.npcList = new ArrayList<>();
            this.save = save;
        } catch (Exception e) {
            throw new RuntimeException("READING FILE ERROR");
        }
    }

    public List<NPCData> parse() throws IOException {
        String line;
        while ((line = bufferedReader.readLine()) != null) {
            String[] data = line.split(":");

            String name = data[0];

            String[] spriteStr = data[1].split(",");
            Sprite sprite = new Sprite(spriteStr[0], spriteStr[1]);

            String[] roomStr = data[2].split(",");
            Position roomID = new Position(Integer.parseInt(roomStr[0]), Integer.parseInt(roomStr[1]));

            String[] posStr = data[3].split(",");
            int x = Integer.parseInt(posStr[0]);
            int y = Integer.parseInt(posStr[1]);

            Quest quest = null;
            if (data.length > 4) {
                String questType = data[4];
                String questTitle = data[5];
                String questDescription = data[6];
                QuestState questState = stringToQuestState(data[7]);

                Reward reward = null;
                if (!data[8].equals("null")) {
                    String[] rewardStr = data[8].split(",");
                    reward = new Reward(new Item(rewardStr[0]), Integer.parseInt(rewardStr[1]));
                }

                if (questType.equals("Quest")) {
                    quest = new Quest(questTitle, questDescription, questState, reward);
                }
                if (questType.equals("FindQuest")) {
                    String[] itemData = data[9].split(",");
                    String itemName = itemData[0];
                    Item item = new Item(itemName);
                    int number = Integer.parseInt(itemData[1]);
                    quest = new FindQuest(questTitle, questDescription, questState, reward, item, number);
                }
                if (questType.equals("HuntQuest")) {
                    String[] enemyData = data[9].split(",");
                    String enemyTypeStr = enemyData[0];
                    EnemyType enemyType = stringToEnemyType(enemyTypeStr);
                    int number = Integer.parseInt(enemyData[1]);
                    quest = new HuntQuest(questTitle, questDescription, questState, reward, enemyType, number);
                }
            }

            NPC npc = NPCFactory.createNPC(x, y, name, sprite, quest);

            if (quest != null) {
                quest.setOwnerName(name);

                if (save.getNpcQuestStates().containsKey(name)) {
                    String savedStateStr = save.getNpcQuestStates().get(name);
                    QuestState savedState = QuestState.valueOf(savedStateStr);

                    npc.getQuest().setCurrentState(savedState);
                }
            }

            npcList.add(new NPCData(roomID, npc));
        }
        return npcList;
    }

    private QuestState stringToQuestState(String string) {
        if (Objects.equals(string, "UNASSIGNED"))     return QuestState.UNASSIGNED;
        if (Objects.equals(string, "IN_PROGRESS"))    return QuestState.IN_PROGRESS;
        if (Objects.equals(string, "CLAIM_REWARD"))   return QuestState.CLAIM_REWARD;
        if (Objects.equals(string, "TALK_TO_NPC"))    return QuestState.TALK_TO_NPC;
        if (Objects.equals(string, "COMPLETED"))      return QuestState.COMPLETED;

        return QuestState.UNASSIGNED;
    }

    private EnemyType stringToEnemyType(String string) {
        if (Objects.equals(string, "ZOMBIE"))     return EnemyType.ZOMBIE;
        if (Objects.equals(string, "SCOUT"))     return EnemyType.SCOUT;

        return EnemyType.ZOMBIE; // fixme
    }
}