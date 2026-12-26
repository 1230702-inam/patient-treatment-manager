package application;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class PatientsGUI {

    private SystemManager SM;

  
    private TextField tfId, tfName, tfAge, tfCondition;

    public PatientsGUI(SystemManager SM) {
        this.SM = SM;
    }

    public void show() {
        Stage stage = new Stage();

        TableView<Patient> table = new TableView<>();

        // الأعمدة
        TableColumn<Patient, Number> idCol = new TableColumn<>("ID");
        TableColumn<Patient, String> nameCol = new TableColumn<>("Name");
        TableColumn<Patient, Number> ageCol = new TableColumn<>("Age");
        TableColumn<Patient, String> conditionCol = new TableColumn<>("Condition");

        // ربط الأعمدة بالـ getters في Patient
        idCol.setCellValueFactory(cellData ->
                new SimpleIntegerProperty(cellData.getValue().getPatientID()));
        nameCol.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getName()));
        ageCol.setCellValueFactory(cellData ->
                new SimpleIntegerProperty(cellData.getValue().getAge()));
        conditionCol.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getCondition()));

        table.getColumns().addAll(idCol, nameCol, ageCol, conditionCol);

        // تعبئة البيانات من allPatientsList
        ObservableList<Patient> data = FXCollections.observableArrayList();
        Node<Patient> current = SM.allPatientsList.getDummy().next;
        while (current != SM.allPatientsList.getDummy()) {
            data.add(current.data);
            current = current.next;
        }
        table.setItems(data);


        tfId = new TextField();
         tfId.setPromptText("ID");
        tfName = new TextField(); 
        tfName.setPromptText("Name");
        tfAge = new TextField(); 
        tfAge.setPromptText("Age");
        tfCondition = new TextField(); 
        tfCondition.setPromptText("Condition");

        HBox inputRow = new HBox(10, tfId, tfName, tfAge, tfCondition);

        // الأزرار 
        Button addBtn = new Button("Add");
        Button updateBtn = new Button("Update");
        Button deleteBtn = new Button("Delete");
        Button nextBtn = new Button("Next");
        Button prevBtn = new Button("Previous");

        //  ربط الكبسات 
        addBtn.setOnAction(e -> {
            try {
                int id = Integer.parseInt(tfId.getText());
                String name = tfName.getText();
                int age = Integer.parseInt(tfAge.getText());
                String cond = tfCondition.getText();

                if (!SM.mp.addPatient(id, name, age, cond)) {
                    showError("Cannot add patient. Check ID or condition.");
                    return;
                }
                refresh(table, data);
                clearFields();

            } catch (Exception ex) {
                showError("Invalid input.");
            }
        });

        // Update
        updateBtn.setOnAction(e -> {
            try {
                int id = Integer.parseInt(tfId.getText());
                String name = tfName.getText();
                int age = Integer.parseInt(tfAge.getText());
                String cond = tfCondition.getText();

                if (!SM.mp.updatePatient(id, name, age, cond)) {
                    showError("Cannot update.");
                    return;
                }
                refresh(table, data);
                clearFields();

            } catch (Exception ex) {
                showError("Invalid input.");
            }
        });

        // Delete
        deleteBtn.setOnAction(e -> {
            try {
                int id = Integer.parseInt(tfId.getText());
                if (!SM.mp.deletePatient(id)) {
                    showError("Cannot delete.");
                    return;
                }
                refresh(table, data);
                clearFields();
            } catch (Exception ex) {
                showError("Invalid ID.");
            }
        });

        // Next / Previous
        nextBtn.setOnAction(e -> {
            int index = table.getSelectionModel().getSelectedIndex();
            if (index < data.size() - 1) table.getSelectionModel().select(index + 1);
        });

        prevBtn.setOnAction(e -> {
            int index = table.getSelectionModel().getSelectedIndex();
            if (index > 0) table.getSelectionModel().select(index - 1);
        });

        VBox box = new VBox(15, table, inputRow, addBtn, updateBtn, deleteBtn, nextBtn, prevBtn);
        box.setStyle("-fx-padding: 20;");

        stage.setScene(new Scene(box, 600, 400));
        stage.setTitle("Patients");
        stage.show();
    }

    //  helper method 
    private void refresh(TableView<Patient> table, ObservableList<Patient> data) {
        data.clear();
        Node<Patient> cur = SM.allPatientsList.getDummy().next;
        while (cur != SM.allPatientsList.getDummy()) {
            data.add(cur.data);
            cur = cur.next;
        }
        table.setItems(data);
    }

    private void clearFields() {
        tfId.clear();
        tfName.clear();
        tfAge.clear();
        tfCondition.clear();
    }

    private void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setContentText(msg);
        a.show();
    }
}
