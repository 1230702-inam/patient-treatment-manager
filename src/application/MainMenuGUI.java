package application;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainMenuGUI {

    private SystemManager SM;

    public MainMenuGUI(SystemManager SM) {
        this.SM = SM;
    }

    public void show() {

    	
        Stage stage = new Stage();

        Button patientsBtn = new Button("Patients");
        Button treatmentsBtn = new Button("Treatments");
        Button medicationsBtn = new Button("Medications");
        Button reportsBtn = new Button("Reports");

        patientsBtn.setOnAction(e -> new PatientsGUI(SM).show());
        treatmentsBtn.setOnAction(e -> new TreatmentsGUI(SM).show());
        medicationsBtn.setOnAction(e -> new MedicationsGUI(SM).show());
        reportsBtn.setOnAction(e -> new ReportsGUI(SM).show());

        VBox box = new VBox(20, patientsBtn, treatmentsBtn, medicationsBtn, reportsBtn);
        box.setStyle("-fx-padding: 30; -fx-background-color: #f3f3f3;");
        box.setPrefWidth(300);

        Scene sc = new Scene(box, 300, 250);
        stage.setScene(sc);
        stage.setTitle("Medical System - Main Menu");
        stage.show();
    }
}
