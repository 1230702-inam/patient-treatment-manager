package application;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class ReportsGUI {

    private SystemManager SM;

    public ReportsGUI(SystemManager SM) {
        this.SM = SM;
    }

    public void show() {
        Stage stage = new Stage();

        ComboBox<String> reportCombo = new ComboBox<>();
        reportCombo.getItems().addAll(
            "Condition Summary Report",
            "Patient Treatment Report",
            "Medication Adherence Report"
        );
        reportCombo.setPromptText("Choose Report");

        TextArea area = new TextArea();
        area.setEditable(false);

        reportCombo.setOnAction(e -> {
            String selected = reportCombo.getValue();
            DoublyLinkedList<String> rep = null;

            if (selected.equals("Condition Summary Report"))
                rep = SM.rm.conditionSummaryReport();
            else if (selected.equals("Patient Treatment Report"))
                rep = SM.rm.patientTreatmentReport();
            else if (selected.equals("Medication Adherence Report"))
                rep = SM.rm.medicationAdherenceReport();

            
            //عرض التقرير
            area.clear();
            Node<String> n = rep.getDummy().next;
            while (n != rep.getDummy()) {
                area.appendText(n.data + "\n\n");
                n = n.next;
            }
        });

        VBox box = new VBox(15, reportCombo, area);
        box.setStyle("-fx-padding: 20;");

        stage.setScene(new Scene(box, 600, 500));
        stage.setTitle("Reports");
        stage.show();
    }
}
