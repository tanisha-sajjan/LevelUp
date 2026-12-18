import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.application.Application;
import javafx.scene.Scene;

public class LevelUpApp extends Application {
    private final QuestManager manager = new QuestManager();
    @Override
    public void start(Stage stage) {
        Label title = new Label("Welcome to LEVEL UP!");

        BorderPane root = new BorderPane();
        Scene scene = new Scene(root, 1000, 650);
        VBox sidebar = new VBox(10);

        Button home = new Button("Home");
        Button quest = new Button("Quests");
        Button reward = new Button("Rewards");
        Button stats = new Button("Stats");
        Button settings = new Button("Settings");

        sidebar.getChildren().addAll(home, quest, reward, stats, settings);
        sidebar.setPrefWidth(200);
        root.setLeft(sidebar);
        root.setCenter(createHomePage());

        stage.setTitle("LEVEL UP");
        stage.setScene(scene);
        stage.show();

        //root.setCenter(createHomePage());

        home.setOnAction(event -> {
            root.setCenter(createHomePage());
        });
        quest.setOnAction(event -> {
            root.setCenter(createQuestsPage());
        });
        reward.setOnAction(event -> {
            root.setCenter(createRewardsPage());
        });
        stats.setOnAction(event -> {
            root.setCenter(createStatsPage());
        });
        settings.setOnAction(event -> {
            root.setCenter(createSettingsPage());
        });
    }

    //page methods
    private VBox createHomePage(){
        Label heading = new Label("Welcome to LevelUP!");
        Label greeting = new Label("Your adventure starts here!");

        VBox page = new VBox(15);
        page.getChildren().addAll(heading,greeting);
        return page;
    }
    private VBox createQuestsPage(){
        Label heading = new Label("Your Quests");
        Label greeting = new Label("Create a quest to begin!");
        Button newQuestbtn = new Button("+Add Quest");

        TextField questNameInput = new TextField();
        questNameInput.setPromptText("Name your quest");
        TextArea questDescInput = new TextArea();
        questDescInput.setPromptText("What must you do to complete your quest?");
        questDescInput.setPrefRowCount(3);
        Label difftext = new Label("How difficult is your quest?");
        Slider questDiffInput = new Slider(1,10,1);
        questDiffInput.setShowTickLabels(true);
        questDiffInput.setShowTickMarks(true);
        questDiffInput.setMajorTickUnit(1);
        questDiffInput.setMinorTickCount(0);
        questDiffInput.setSnapToTicks(true);
        Button submit = new Button("Create Quest");

        submit.setOnAction(event -> {
            String questName = questNameInput.getText();
            String questDesc = questDescInput.getText();
            int questDiff = (int) questDiffInput.getValue();

            Quest newQuest = new Quest(questName, questDesc,false,questDiff);
            manager.addQuest(newQuest);
            System.out.print(manager.toString());

            questNameInput.clear();
            questDescInput.clear();
            questDiffInput.setValue(1);
        });


        VBox page = new VBox(15);
        page.getChildren().addAll(heading,greeting,newQuestbtn,questNameInput, questDescInput, difftext, questDiffInput, submit);
        return page;
    }
    private VBox createRewardsPage(){
        Label heading = new Label("Your Rewards");
        Label greeting = new Label("A little treat for completing your quests!");

        VBox page = new VBox(15);
        page.getChildren().addAll(heading,greeting);
        return page;
    }
    private VBox createStatsPage(){
        Label heading = new Label("Player Stats");
        Label level = new Label("Level: 2");
        Label xp = new Label("XP: 200");

        VBox page = new VBox(15);
        page.getChildren().addAll(heading,level,xp);
        return page;
    }
    private VBox createSettingsPage(){
        Label heading = new Label("Settings");

        VBox page = new VBox(15);
        page.getChildren().addAll(heading);
        return page;
    }

    public static void main(String[] args) {
        launch(args);
    }
}