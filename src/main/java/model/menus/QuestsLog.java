package model.menus;

import com.googlecode.lanterna.TextColor;
import model.quests.Quest;
import model.quests.QuestState;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class QuestsLog extends Menu{
    private final List<Quest> allQuests;

    public QuestsLog(Quest activeQuest,  List<Quest> completedQuests) {
        super(Arrays.asList("Q U E S T S  L O G"));
        this.allQuests = new ArrayList<>(); //FIXME load from save!

        if (activeQuest != null) allQuests.add(activeQuest);
        if (completedQuests != null) allQuests.addAll(completedQuests);

        this.options = new ArrayList<>();

        for (Quest q : allQuests) {
            System.out.println(q.toString());
            if (q.toString().contains("The quest has been completed")) {
                System.out.println("YES");
                continue;
            }
            this.options.add(new OptionButton(q.getTitle(), TextColor.ANSI.WHITE, TextColor.ANSI.YELLOW));
        }

        this.options.add(new OptionButton("EXIT", TextColor.ANSI.GREEN, TextColor.ANSI.RED));

        this.setSelectedButton(0);
    }

    public List<Quest> getAllQuests() { return allQuests; }

    public Quest getSelectedQuest() {
        if (selectedButtonIndex < allQuests.size()) {
            return allQuests.get(selectedButtonIndex);
        }
        return null;
    }

    public boolean isExitSelected() {
        return getSelectedButton().getName().equals("EXIT");
    }
}
