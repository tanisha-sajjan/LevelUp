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

    public void questandid(){
        for(Quest quest : tasks){
            System.out.println("name: "+quest.getQuest()+" id: "+quest.getQuestID());
        }
    }

    public Quest getQuestById(int id){
        for(Quest a:tasks){
            if(id == a.getQuestID()) {
                return a;
            }
        }
        return null;
    }
    public ArrayList<Quest> getQuests(){
        return new ArrayList<>(tasks);
    }

    public boolean deleteQuest(int id){
        return tasks.remove(getQuestById(id));
    }

    public boolean editQuest(int id, String name, String description, int difficulty){
        Quest a = getQuestById(id);
        if(a != null && difficulty<=10 && difficulty>0){
            a.setQuest(name);
            a.setDescription(description);
            a.setDifficulty(difficulty);
            return true;
        }else{
            return false;
        }
    }

    public boolean completeQuest(int id){
        Quest a = getQuestById(id);
        if(a != null && !a.getStatus()){
            a.setStatus(true);
            return true;
        }else {
            return false;
        }
    }

    public void displayCompletedQuests(){
        for(Quest a: tasks){
            if(a.getStatus()){
                System.out.println(a.toString());
            }
        }
    }

    public int completedQuestsCount(){
        int count = 0;
        for(Quest a: tasks){
            if(a.getStatus()){
                count++;
            }
        }
        return count;
    }

    public void displayActiveQuests() {
        for (Quest a : tasks) {
            if (!a.getStatus()) {
                System.out.println(a.toString());
            }
        }
    }

    public int activeQuestCount(){
        int count = 0;
        for(Quest a: tasks){
            if(!a.getStatus()){
                count++;
            }
        }
        return count;
    }

    @Override
    public String toString() {
        return "Total Quests: "+tasks.size()+"\nActive Quests: "+ activeQuestCount()+"\nCompleted Quests: "+completedQuestsCount();
    }

    //DAY TWO TASKS
        //DELETE QUESTS
        //EDIT QUESTS
        //COMPLETE QUEST
        //FILTER ACTIVE AND COMPLETED
        /*============================
                  LEVEL UP
        ============================

        1. Create a quest
        2. View all quests
        3. Edit a quest
        4. Delete a quest
        5. Complete a quest
        6. View active quests
        7. View completed quests
        8. Exit

        Total quests: 5
        Completed quests: 2

        What would you like to do?
        * */
}
