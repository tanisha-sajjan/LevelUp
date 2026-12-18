import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.application.Application;
import javafx.scene.Scene;

import java.util.ArrayList;

public class LevelUpApp extends Application {
    private final QuestManager manager = new QuestManager();
    private final Player adventurer = new Player("Adventurer");

    @Override
    public void start(Stage stage) {
        Label title = new Label("Welcome to LEVEL UP!");
        title.getStyleClass().add("sidebar-title");

        BorderPane root = new BorderPane();
        Scene scene = new Scene(root, 1000, 650);
        scene.getStylesheets().add(
                getClass().getResource("/style.css").toExternalForm()
        );
        VBox sidebar = new VBox(10);
        sidebar.getStyleClass().add("sidebar");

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

    // page methods
    private VBox createHomePage(){
        Label heading = new Label("Welcome to LevelUP!");
        heading.getStyleClass().add("page-heading");

        Label greeting = new Label("Your adventure starts here!");
        greeting.getStyleClass().add("subtitle");

        VBox page = new VBox(15);
        page.getStyleClass().add("page");

        page.getChildren().addAll(heading,greeting);
        ArrayList<Quest> quests = new ArrayList<>(manager.getQuests());
        for(Quest a:quests){
            VBox questCard = new VBox(5);
            questCard.getStyleClass().add("quest-card");

            Label name = new Label("Quest name: "+a.getQuest());
            name.getStyleClass().add("quest-title");

            Label desc = new Label("Quest description: "+a.getDescription());
            desc.getStyleClass().add("quest-description");

            Label diff = new Label("Quest difficulty: "+a.getDifficulty());
            diff.getStyleClass().add("quest-difficulty");

            Button compQuest = new Button("Complete Quest");
            compQuest.getStyleClass().add("complete-button");

            compQuest.setDisable(a.getStatus());
            String statusVal = a.getStatus() ? "Complete" : "Incomplete";

            Label status = new Label("Quest status: "+ statusVal);
            status.getStyleClass().add("quest-status");

            compQuest.setOnAction(event -> {
                if(manager.completeQuest(a.getQuestID())){
                    status.setText("Quest status: Complete");
                    compQuest.setDisable(true);
                    adventurer.updateXP(true, a.getXp());
                }
            });
            questCard.getChildren().addAll(name, desc, diff, status,compQuest);
            page.getChildren().add(questCard);
        }

        return page;
    }

    private VBox createQuestsPage(){
        Label heading = new Label("Your Quests");
        heading.getStyleClass().add("page-heading");

        Label greeting = new Label("Create a quest to begin!");
        greeting.getStyleClass().add("subtitle");

        VBox page = new VBox(15);
        page.getStyleClass().add("page");

        Button newQuestbtn = new Button("+Add Quest");
        newQuestbtn.getStyleClass().add("add-quest-button");

        newQuestbtn.setOnAction(event -> {
            newQuestbtn.setDisable(true);
            TextField questNameInput = new TextField();
            questNameInput.setPromptText("Name your quest");
            TextArea questDescInput = new TextArea();
            questDescInput.setPromptText("What must you do to complete your quest?");
            questDescInput.setPrefRowCount(3);

            Label difftext = new Label("How difficult is your quest?");
            difftext.getStyleClass().add("quest-difficulty");

            Slider questDiffInput = new Slider(1,10,1);
            questDiffInput.setShowTickLabels(true);
            questDiffInput.setShowTickMarks(true);
            questDiffInput.setMajorTickUnit(1);
            questDiffInput.setMinorTickCount(0);
            questDiffInput.setSnapToTicks(true);

            Button submit = new Button("Create Quest");
            submit.getStyleClass().add("add-quest-button");

            submit.setOnAction(task -> {
                String questName = questNameInput.getText();
                if(questName.isBlank()){
                    return;
                }
                String questDesc = questDescInput.getText();
                int questDiff = (int) questDiffInput.getValue();

                Quest newQuest = new Quest(questName, questDesc,false,questDiff);
                manager.addQuest(newQuest);
                System.out.print(manager.toString());

                questNameInput.clear();
                questDescInput.clear();
                questDiffInput.setValue(1);
            });
            page.getChildren().addAll(questNameInput, questDescInput, difftext, questDiffInput, submit);
        });
        page.getChildren().addAll(heading,greeting,newQuestbtn);
        return page;
    }

    private VBox createRewardsPage(){
        Label heading = new Label("Your Rewards");
        heading.getStyleClass().add("page-heading");

        Label greeting = new Label("A little treat for completing your quests!");
        greeting.getStyleClass().add("subtitle");

        VBox page = new VBox(15);
        page.getStyleClass().add("page");

        page.getChildren().addAll(heading,greeting);
        return page;
    }

    private VBox createStatsPage(){
        Label heading = new Label("Player Stats");
        heading.getStyleClass().add("page-heading");

        Label level = new Label("Level: "+adventurer.getLevel());
        level.getStyleClass().add("stat-value");

        Label xp = new Label("XP: "+adventurer.getXp());
        xp.getStyleClass().add("stat-value");

        ProgressBar p = new ProgressBar();
        p.setProgress((adventurer.getXp()%100)/100.0);

        VBox page = new VBox(15);
        page.getStyleClass().add("page");

        page.getChildren().addAll(heading,level,xp,p);
        return page;
    }

    private VBox createSettingsPage(){
        Label heading = new Label("Settings");
        heading.getStyleClass().add("page-heading");

        VBox page = new VBox(15);
        page.getStyleClass().add("page");

        page.getChildren().addAll(heading);
        return page;
    }

    public static void main(String[] args) {
        launch(args);
    }
}