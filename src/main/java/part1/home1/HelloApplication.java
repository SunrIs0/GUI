package part1.home1;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.*;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {

        Pane root = new Pane();

        VBox mainBox = new VBox(10);
        mainBox.setAlignment(Pos.CENTER);

        TextField nameField = new TextField();
        nameField.setPromptText("Name");
        Label nameError = new Label();

        TextField surField = new TextField();
        surField.setPromptText("Surname");
        Label surError = new Label();

        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone");

        ComboBox<String> campus = new ComboBox<>();
        campus.getItems().addAll("Dnipro", "Kyiv");
        campus.setPromptText("Campus");
        Label campusError = new Label();

        TextArea motivationArea = new TextArea();
        motivationArea.setPromptText("Motivation text");
        motivationArea.setPrefHeight(80);

        Button submit = new Button("Submit");
        Button saveBtn = new Button("Save file");

        TextArea reportArea = new TextArea();
        reportArea.setPrefSize(260, 120);

        HBox nameBox = new HBox(10, nameField, nameError);
        HBox surnameBox = new HBox(10, surField, surError);
        HBox phoneBox = new HBox(10, phoneField);
        HBox campusLine = new HBox(10, campus, campusError);

        mainBox.getChildren().addAll(nameBox, surnameBox, phoneBox,
                campusLine, motivationArea, submit, saveBtn, reportArea);

        root.getChildren().add(mainBox);

        submit.setOnAction(e -> {
            boolean select = true;

            nameError.setText("");
            surError.setText("");
            campusError.setText("");

            if (nameField.getText().isEmpty()) {
                nameError.setText("required");
                select = false;
            }

            if (surField.getText().isEmpty()) {
                surError.setText("!!!!");
                select = false;
            }

            if (campus.getValue() == null) {
                campusError.setText("PLS select");
                select = false;
            }

            if (select) {
                reportArea.setText("Inf \n"
                        + "Name: " + nameField.getText() + "\n"
                        + "Surname: " + surField.getText() + "\n"
                        + "Phone: " + phoneField.getText() + "\n"
                        + "Campus: " + campus.getValue());
            }
        });

        saveBtn.setOnAction(e -> {
            try {
                String baseName = surField.getText() + "_" + nameField.getText();

                BufferedWriter formWriter = new BufferedWriter(
                        new FileWriter(baseName + "_form.txt"));

                formWriter.write(nameField.getText() + "\n"
                        + surField.getText() + "\n"
                        + phoneField.getText() + "\n"
                        + String.valueOf(campus.getValue()));


                formWriter.close();

                BufferedWriter motivationWriter = new BufferedWriter(
                        new FileWriter(baseName + "_motivation.txt"));
                motivationWriter.write(motivationArea.getText());
                motivationWriter.close();

                reportArea.setText("Saved to files successfully");

            } catch (IOException ex) {
                reportArea.setText("Error saving file");
            }
        });

        Scene scene = new Scene(root, 400, 420);
        stage.setTitle("AUK Bachelors apl");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
