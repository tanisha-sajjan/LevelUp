import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {
    public void main(String[] args){
        boolean running = true;
        Scanner scan = new Scanner(System.in);
        QuestManager manager = new QuestManager();
        while(running) {
            System.out.println("============================\n" + "          LEVEL UP\n" + "============================");
            System.out.println("");
            System.out.println("1. Create a quest");
            System.out.println("2. View all quests");
            System.out.println("3. Edit a quest");
            System.out.println("4. Delete a quest");
            System.out.println("5. Complete a quest");
            System.out.println("6. Display active quests");
            System.out.println("7. Display completed quests");
            System.out.println("8. Exit");
            System.out.println("");
            String cmd = "";
            System.out.println(manager.toString());
            while(!cmd.equals("1") && !cmd.equals("2") && !cmd.equals("3") && !cmd.equals("4") && !cmd.equals("5") && !cmd.equals("6") && !cmd.equals("7") && !cmd.equals("8")){
                System.out.println("What would you like to do?");
                cmd = scan.nextLine();
            }
            switch(cmd){
                case "1" -> {
                    System.out.println("What is the name of your quest? ");
                    String name = scan.nextLine();
                    System.out.println("What is your quest? ");
                    String desc = scan.nextLine();

                    String status = "";
                    boolean done;
                    while(!status.equals("y") && !status.equals("n")){
                        System.out.println("Have you completed this quest? (enter 'y' for yes 'n' for no): ");
                        status = scan.nextLine();
                    }
                    if(status.equals("y")){
                        done = true;
                    }else{
                        done = false;
                    }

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

                    Quest math = new Quest(name, desc, done, difficult);
                    manager.addQuest(math);}
                case "2" -> {manager.displayQuests();}
                //edit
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
                //delete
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
                //complete
                case "5" -> {
                    System.out.println("Which quest did you complete? (enter quest number)");
                    manager.displayActiveQuests();
                    int id = scan.nextInt();
                    scan.nextLine();
                    manager.completeQuest(id);
                }
                case "6" -> {manager.displayActiveQuests();}
                case "7" -> {manager.displayCompletedQuests();}
                case "8" -> {running=false;}
            }
        }

        scan.close();
    }
}
