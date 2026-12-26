package application;

import javafx.application.Application;
import javafx.stage.Stage;


public class Main extends Application {

    public static SystemManager SM;

    @Override
    public void start(Stage primaryStage) {

        // أول ما يشتغل البرنامج بنعمل SystemManager
        SM = new SystemManager();

        new MainMenuGUI(SM).show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
