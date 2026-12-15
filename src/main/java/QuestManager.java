import java.util.ArrayList;
public class QuestManager {

    private ArrayList<Quest> tasks = new ArrayList<>();
    public void addQuest(Quest a){
        tasks.add(a);
    }
    public void displayQuests(){
        for(Quest quest : tasks){
            System.out.println(quest.toString());
        }
    }
    public int getQuestCount(){
        return tasks.size();
    }
}
