import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {
    public void main(String[] args){
        boolean running = true;
        Scanner scan = new Scanner(System.in);
        QuestManager manager = new QuestManager();

        //USER SET UP
        System.out.println("What is your name? ");
        String userName = scan.nextLine();
        Player player1 = new Player(userName);
        System.out.println("Hello "+player1.getName()+"! You are currently a level "+player1.getLevel()+" player. Create and complete quests to level up and gain special privileges.");

        //TASK CREATION AND MANAGEMENT
        while(running) {
            System.out.println("============================\n" + "          LEVEL UP\n" + "============================\n");

            System.out.println("1. Create a quest");
            System.out.println("2. View all quests");
            System.out.println("3. Edit a quest");
            System.out.println("4. Delete a quest");
            System.out.println("5. Complete a quest");
            System.out.println("6. Display active quests");
            System.out.println("7. Display completed quests");
            System.out.println("8. Exit\n");

            String cmd = "";
            System.out.println("Quest Stats: ");
            System.out.println(manager.toString());
            System.out.println("\n"+player1.getName()+"'s Stats: ");
            System.out.println(player1.toString());
            while(!cmd.equals("1") && !cmd.equals("2") && !cmd.equals("3") && !cmd.equals("4") && !cmd.equals("5") && !cmd.equals("6") && !cmd.equals("7") && !cmd.equals("8")){
                System.out.println("What would you like to do?");
                cmd = scan.nextLine();
            }
            switch(cmd){
                //CREATE A QUEST
                case "1" -> {
                    System.out.println("What is the name of your quest? ");
                    String name = scan.nextLine();
                    System.out.println("What is your quest? ");
                    String desc = scan.nextLine();
                    int difficult = 0;
                    while(difficult <= 0 || difficult > 10){
                        try{
                            System.out.println("How difficult is this quest? (1-10): ");
                            difficult = scan.nextInt();
                        } catch(InputMismatchException a){
                            System.out.println("Not a number between 1 and 10");
                            scan.nextLine();
                        }
                    }
                    scan.nextLine();
                    String status = "";
                    boolean done;
                    while(!status.equals("y") && !status.equals("n")){
                        System.out.println("Have you completed this quest? (enter 'y' for yes 'n' for no): ");
                        status = scan.nextLine();
                    }
                    if(status.equals("y")){
                        done = true;
                        int curLevel = player1.getLevel();
                        player1.updateXP(true, difficult);
                        System.out.println("Congrats! You have completed a Quest! +"+difficult+"XP");
                        int levelAfter = player1.getLevel();
                        if(curLevel != levelAfter){
                            System.out.println("Congrats, you leveled up!\nYou are now level: "+levelAfter);
                        }
                    }else{
                        done = false;
                    }


                    Quest newQuest = new Quest(name, desc, done, difficult);
                    manager.addQuest(newQuest);}
                //VIEW ALL QUESTS
                case "2" -> {manager.displayQuests();}
                //EDIT QUESTS
                case "3" -> {
                    System.out.println("Which quest would you like to edit? (enter quest number)");
                    manager.questandid();
                    int id = scan.nextInt();
                    scan.nextLine();
                    Quest a = manager.getQuestById(id);
                    if(a == null){
                        System.out.println("Quest not found");
                        break;
                    } else{
                        System.out.println("Which feature would you like to change?\n type 1 for name, 2 for description, 3 for difficulty");
                        String changeChoice = scan.nextLine();
                        switch(changeChoice){
                            case "1" -> {
                                System.out.println("What would you like to change the quest name to? ");
                                String newName = scan.nextLine();
                                manager.editQuest(id, newName, a.getDescription(), a.getDifficulty());
                            }
                            case "2" -> {
                                System.out.println("What would you like to change the quest description to? ");
                                String newDescription = scan.nextLine();
                                manager.editQuest(id, a.getQuest(), newDescription, a.getDifficulty());
                            }
                            case "3" -> {
                                System.out.println("What would you like to change the quest difficulty to? ");
                                int newDiff = scan.nextInt();
                                scan.nextLine();
                                manager.editQuest(id, a.getQuest(), a.getDescription(), newDiff);
                            }
                        }
                    }
                }
                //DELETE QUESTS
                case "4" -> {
                    System.out.println("Which quest would you like to edit? (enter quest number)");
                    manager.questandid();
                    int id = scan.nextInt();
                    scan.nextLine();
                    if(manager.deleteQuest(id)){
                        System.out.println("Quest successfully deleted!");
                    }else{
                        System.out.println("Quest not found.");
                    }
                }
                //COMPLETE QUESTS
                case "5" -> {
                    System.out.println("Which quest did you complete? (enter quest number)");
                    manager.displayActiveQuests();
                    int id = scan.nextInt();
                    scan.nextLine();
                    if(manager.completeQuest(id)){
                        Quest  a = manager.getQuestById(id);
                        int curLevel = player1.getLevel();
                        player1.updateXP(true, a.getXp());
                        System.out.println("Congrats! You have completed a Quest! +"+a.getXp()+"XP");
                        int levelAfter = player1.getLevel();
                        if(curLevel != levelAfter){
                            System.out.println("Congrats, you leveled up!\nYou are now level: "+levelAfter);
                        }
                    }else{
                        System.out.println("Quest not found or was completed earlier");
                    }
                }
                //DISPLAY ACTIVE QUESTS
                case "6" -> {manager.displayActiveQuests();}
                //DISPLAY COMPLETED QUESTS
                case "7" -> {manager.displayCompletedQuests();}
                //EXIT LEVEL UP
                case "8" -> {running=false;}
            }
        }

        scan.close();
    }
}