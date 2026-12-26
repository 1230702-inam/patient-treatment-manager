package application;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class TreatmentsGUI {

    private SystemManager SM;

    // تكست فيلد عشان اليوزر يدخل الداتا
    private TextField tfPatientId, tfTreatmentId, tfType, tfStart, tfEnd;

    public TreatmentsGUI(SystemManager SM) {
        this.SM = SM;
    }

    public void show() {
        Stage stage = new Stage();

        TableView<Treatment> table = new TableView<>();

        TableColumn<Treatment, String> typeCol = new TableColumn<>("Treatment Type");
        TableColumn<Treatment, String> startCol = new TableColumn<>("Start Date");
        TableColumn<Treatment, String> endCol = new TableColumn<>("End Date");

        // ربط الأعمدة مع الجيترز تبع التريتمنت
        typeCol.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getTreatmentType()));
        startCol.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getStartDate()));
        endCol.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getEndDate()));

        table.getColumns().addAll(typeCol, startCol, endCol);

        // تعبئة الداتا من ليست كل التريتمنتس
        ObservableList<Treatment> data = FXCollections.observableArrayList();
        refreshTreatmentsTable(table, data);

        // هون منخلي اليوزر يدخل داتا التريتمنت و الايدي تبع البيشنت
        tfPatientId = new TextField();
        tfPatientId.setPromptText("Patient ID");

        tfTreatmentId = new TextField();
        tfTreatmentId.setPromptText("Treatment ID");

        tfType = new TextField();
        tfType.setPromptText("Type");

        tfStart = new TextField();
        tfStart.setPromptText("Start Date");

        tfEnd = new TextField();
        tfEnd.setPromptText("End Date");

        HBox inputRow = new HBox(10, tfPatientId, tfTreatmentId, tfType, tfStart, tfEnd);

        Button addBtn = new Button("Add Treatment");
        Button deleteBtn = new Button("Delete Treatment");

        // كبسة اضافة تريتمنت
        addBtn.setOnAction(e -> {
            try {
                int patientId = Integer.parseInt(tfPatientId.getText().trim());
                String tid = tfTreatmentId.getText().trim();
                String type = tfType.getText().trim();
                String start = tfStart.getText().trim();
                String end = tfEnd.getText().trim();

                if (tid.isEmpty() || type.isEmpty() || start.isEmpty() || end.isEmpty()) {
                    showError("Please fill all fields.");
                    return;
                }

                // نعمل اوبجكت تريتمنت
                Treatment t = new Treatment(tid, type, start, end);

                // نضيف التريتمنت للبيشنت عن طريق المانجر
                boolean ok = SM.mp.addTreatmentToPatient(patientId, t);
                if (!ok) {
                    // ممكن الايدي غلط او نوع التريتمنت مش مسموح لهاي الحالة
                    showError("Cannot add treatment (check patient ID or condition rules).");
                    return;
                }

                // كمان نضيفه لليست كل التريتمنتس العامة
                SM.allTreatmentsList.add(t);

                refreshTreatmentsTable(table, data);
                clearFields();

            } catch (NumberFormatException ex) {
                showError("Patient ID must be a number.");
            } catch (Exception ex) {
                showError("Unexpected error while adding treatment.");
            }
        });

        // كبسة حذف تريتمنت من البيشنت و من الليست العامة
        deleteBtn.setOnAction(e -> {
            try {
                int patientId = Integer.parseInt(tfPatientId.getText().trim());
                String tid = tfTreatmentId.getText().trim();

                if (tid.isEmpty()) {
                    showError("Please enter Treatment ID.");
                    return;
                }

                boolean ok = SM.mp.deleteTreatmentFromPatient(patientId, tid);
                if (!ok) {
                    showError("Cannot delete treatment (check patient ID and treatment ID).");
                    return;
                }

                // نحذف من ليست كل التريتمنتس كمان
                Node<Treatment> curr = SM.allTreatmentsList.getDummy().next;
                while (curr != SM.allTreatmentsList.getDummy()) {
                    if (curr.data.getTreatmentID().equalsIgnoreCase(tid)) {
                        SM.allTreatmentsList.delete(curr);
                        break;
                    }
                    curr = curr.next;
                }

                refreshTreatmentsTable(table, data);
                clearFields();

            } catch (NumberFormatException ex) {
                showError("Patient ID must be a number.");
            } catch (Exception ex) {
                showError("Unexpected error while deleting treatment.");
            }
        });

        VBox box = new VBox(15, table, inputRow, addBtn, deleteBtn);
        box.setStyle("-fx-padding: 20;");

        stage.setScene(new Scene(box, 700, 450));
        stage.setTitle("Treatments");
        stage.show();
    }

    // ميثود ريفرش عشان نعبّي التيبل من الليست
    private void refreshTreatmentsTable(TableView<Treatment> table, ObservableList<Treatment> data) {
        data.clear();
        Node<Treatment> cur = SM.allTreatmentsList.getDummy().next;
        while (cur != SM.allTreatmentsList.getDummy()) {
            data.add(cur.data);
            cur = cur.next;
        }
        table.setItems(data);
    }

    private void clearFields() {
        tfPatientId.clear();
        tfTreatmentId.clear();
        tfType.clear();
        tfStart.clear();
        tfEnd.clear();
    }

    private void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}
