package com.example.test_softwaretechnik_fx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;

import java.io.IOException;


public class HR {

    private boolean choiceBoxAusgefuellt = false;
    private String name;

    @FXML
    private ChoiceBox<String> krankheitChoiceBox;

    @FXML
    private TextArea krankheitTextArea;

    @FXML
    private DatePicker datePicker;

    @FXML
    private Label selectedMitarbeiterLabel;


    public void fillChoiceBox() {
        if (!choiceBoxAusgefuellt) {
            for (String mitarbeiter : Mitarbeiter.mitarbeiterHashMap.keySet()) {
                krankheitChoiceBox.getItems().add(mitarbeiter);
            }
            choiceBoxAusgefuellt = true;
        }
    }

    public void mitarbeiterAuswahl(){
        krankheitChoiceBox.setOnAction(event -> {
            String item =  krankheitChoiceBox.getValue();
            selectedMitarbeiterLabel.setText("Mitarbeiter: " + item);
        });
    }

    public void krankheitHinzufuegen(){
        krankheitTextArea.appendText(datePicker.getValue().toString() + " " + krankheitChoiceBox.getValue() + "\n");
    }









    // ab hier Methoden zum Fenster switchen

    public void switchtoLoginScene(ActionEvent event) throws IOException {
        SceneController.switchtoLoginScene(event);
    }

    public void switchtoHRAnsichtScene(ActionEvent event) throws IOException {
        SceneController.switchtoHrAnsichtScene(event);
    }

    public void switchtoHRGesamtstatistikenMitarbeiterScene(ActionEvent event) throws IOException {
        SceneController.switchtoHrStatistikMitarbeiterScene(event);
    }

    public void switchtoHRVermerkUrlaubScene(ActionEvent event) throws IOException {
        SceneController.switchtoHrVermerkUrlaubScene(event);
    }

    public void switchtoHRVermerkKrankheitScene(ActionEvent event) throws IOException {
        SceneController.switchtoHrVermerkKrankheitScene(event);
    }

}
