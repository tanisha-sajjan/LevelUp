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
            System.out.println("3. Exit");
            System.out.println("");
            String cmd = "";
            while(!cmd.equals("1") && !cmd.equals("2") && !cmd.equals("3")){
                System.out.println("What would you like to do? (enter 1, 2, or 3)");
                cmd = scan.nextLine();
            }
            if(cmd.equals("1")){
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
                manager.addQuest(math);
            } else if(cmd.equals("2")){
                manager.displayQuests();
            } else if(cmd.equals("3")){
                running=false;
            }
        }

        scan.close();
    }
}
