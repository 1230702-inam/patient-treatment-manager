package application;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MedicationsGUI {

    private SystemManager SM;

    // تكست فيلد لادخال بيانات الدواء والبيشنت
    private TextField tfPatientId, tfMedId, tfName, tfDosage, tfFreq;

    public MedicationsGUI(SystemManager SM) {
        this.SM = SM;
    }

    public void show() {
        Stage stage = new Stage();

        TableView<Medication> table = new TableView<>();

        TableColumn<Medication, String> nameCol = new TableColumn<>("Medication");
        TableColumn<Medication, String> dosageCol = new TableColumn<>("Dosage");
        TableColumn<Medication, String> freqCol = new TableColumn<>("Frequency");

        // ربط الأعمدة مع الجيترز تبع الدواء
        nameCol.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getMedicationName()));
        dosageCol.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getMedicationDosage()));
        freqCol.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getMedicationFrequency()));

        table.getColumns().addAll(nameCol, dosageCol, freqCol);

        // تعبئة الداتا من ليست كل الادوية
        ObservableList<Medication> data = FXCollections.observableArrayList();
        refreshMedicationsTable(table, data);

        //ادخال المعلومات 
        tfPatientId = new TextField();
        tfPatientId.setPromptText("Patient ID");

        tfMedId = new TextField();
        tfMedId.setPromptText("Medication ID");

        tfName = new TextField();
        tfName.setPromptText("Name");

        tfDosage = new TextField();
        tfDosage.setPromptText("Dosage");

        tfFreq = new TextField();
        tfFreq.setPromptText("Frequency");

        HBox inputRow = new HBox(10, tfPatientId, tfMedId, tfName, tfDosage, tfFreq);

        Button addBtn = new Button("Add Medication");
        Button deleteBtn = new Button("Delete Medication");

        // اضافة دواء جديد لبيشنت
        addBtn.setOnAction(e -> {
            try {
                int patientId = Integer.parseInt(tfPatientId.getText().trim());
                String mid = tfMedId.getText().trim();
                String name = tfName.getText().trim();
                String dosage = tfDosage.getText().trim();
                String freq = tfFreq.getText().trim();

                if (mid.isEmpty() || name.isEmpty() || dosage.isEmpty() || freq.isEmpty()) {
                    showError("Please fill all fields.");
                    return;
                }

                Medication m = new Medication(mid, name, dosage, freq);

                boolean ok = SM.mp.addMedicToPatient(patientId, m);
                if (!ok) {
                    // ممكن البيشنت مش موجود او الدواء مش مسموح لحالته
                    showError("Cannot add medication check patient ID or condition rules");
                    return;
                }

                // نضيفه كمان لليست كل الادوية
                SM.allMedicationsList.add(m);

                refreshMedicationsTable(table, data);
                clearFields();

            } catch (NumberFormatException ex) {
                showError("Patient ID must be a number");
            } catch (Exception ex) {
                showError("Unexpected error while adding medication");
            }
        });

        // حذف دواء من البيشنت + من ليست كل الادوية
        deleteBtn.setOnAction(e -> {
            try {
                int patientId = Integer.parseInt(tfPatientId.getText().trim());
                String mid = tfMedId.getText().trim();

                if (mid.isEmpty()) {
                    showError("Please enter Medication ID.");
                    return;
                }

                boolean ok = SM.mp.deleteMedicFromPatient(patientId, mid);
                if (!ok) {
                    showError("Cannot delete medication (check patient ID and medication ID).");
                    return;
                }

                // نحذف من ليست كل الادوية
                Node<Medication> curr = SM.allMedicationsList.getDummy().next;
                while (curr != SM.allMedicationsList.getDummy()) {
                    if (curr.data.getMedicationID().equalsIgnoreCase(mid)) {
                        SM.allMedicationsList.delete(curr);
                        break;
                    }
                    curr = curr.next;
                }

                refreshMedicationsTable(table, data);
                clearFields();

            } catch (NumberFormatException ex) {
                showError("Patient ID must be a number.");
            } catch (Exception ex) {
                showError("Unexpected error while deleting medication.");
            }
        });

        VBox box = new VBox(15, table, inputRow, addBtn, deleteBtn);
        box.setStyle("-fx-padding: 20;");

        stage.setScene(new Scene(box, 700, 450));
        stage.setTitle("Medications");
        stage.show();
    }

    // ريفرش لتيبل الادوية
    private void refreshMedicationsTable(TableView<Medication> table, ObservableList<Medication> data) {
        data.clear();
        Node<Medication> cur = SM.allMedicationsList.getDummy().next;
        while (cur != SM.allMedicationsList.getDummy()) {
            data.add(cur.data);
            cur = cur.next;
        }
        table.setItems(data);
    }

    private void clearFields() {
        tfPatientId.clear();
        tfMedId.clear();
        tfName.clear();
        tfDosage.clear();
        tfFreq.clear();
    }

    private void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}
