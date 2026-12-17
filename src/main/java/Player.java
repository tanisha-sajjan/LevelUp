public class Player {
    /*Player name
    * Level
    * XP
    * Type */

    private String name;
    private int level = 0;
    private int xp = 0;

    Player(String name){
        this.name = name;
    }

    //GETTERS
    public String getName(){
        return name;
    }
    public int getLevel() {
        return xp/100;
    }
    public int getXp() {
        return xp;
    }

    //SETTERS
    public void setName(String name){
        this.name=name;
    }

    //METHODS
    public void updateXP(boolean add, int amount){
        //true = add, false = subtract
        if(add){
            this.xp += amount;
        }else{
            this.xp -= amount;
        }
    }
    public int CalcLevel(){
        level = xp/100;
        return level;
    }
    public int nextLevel(){
        return xp%100;
    }

    @Override
    public String toString() {
        return "Level: "+level+"\nXP: "+xp;
    }
}
