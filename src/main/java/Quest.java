public class Quest {
    /*
      Quest 1
      Title: Study Java
      Difficulty: Medium
      XP Reward: 30
      Status: Incomplete
     */

    //VARS
    private String quest;
    private String description;
    private boolean status;
    private String statusVal;
    private int difficulty;
    private String difficultyRange;
    private double xp;
    private static int questNum;
    private int questID;

    Quest(String quest, String description, boolean status, int difficulty){
        this.quest = quest;
        this.description = description;
        this.status = status;
        this.difficulty = difficulty;
        this.xp = difficulty*10;
        questNum++;
        this.questID = questNum;

        setDifficultyRange();
        setStatusVal();
    }

    //GETTERS
    public String getQuest() {
        return quest;
    }
    public String getDescription() {
        return description;
    }
    public boolean getStatus(){
        return status;
    }
    public int getDifficulty() {
        return difficulty;
    }
    public double getXp() {
        return xp;
    }
    public static int getQuestNum() {
        return questNum;
    }
    public int getQuestID(){
        return questID;
    }

    //SETTER
    public void setQuest(String n){
        quest = n;
    }
    public void setDescription(String n){
        description = n;
    }
    public void setStatus(boolean n){
        status = n;
        setStatusVal();
    }
    public void setDifficulty(int n){
        difficulty = n;
        xp = n*10;
        setDifficultyRange();
    }

    //DIFFICULTY STATUS
    private void setDifficultyRange(){
        if(difficulty <= 4){
            difficultyRange = "easy";
        }else if(difficulty<=6){
            difficultyRange = "medium";
        }else{
            difficultyRange = "hard";
        }
    }

    //QUEST STATUS
    private void setStatusVal(){
        if(status){
            statusVal = "Complete";
        }else{
            statusVal = "Incomplete";
        }
    }

    @Override
    public String toString(){
        return "Quest "+questID+"\nTitle: "+quest+"\nDifficulty: "+difficultyRange+"\nXP Reward: "+xp+"\nStatus: "+statusVal;
    }
}