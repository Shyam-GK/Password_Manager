package com.passwordmanager;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class AddCardController {
    @FXML private TextField nameField, cardholderField, brandField, numberField, cvvField;
    @FXML private ComboBox<Integer> monthCombo, yearCombo;
    @FXML private Button saveButton, cancelButton;

    private int userId;
    private Stage stage;

    public void setUserId(int userId) { this.userId = userId; }
    public void setStage(Stage stage) { this.stage = stage; }

    @FXML
    private void handleSave() {
        CardItem item = new CardItem(userId, nameField.getText(), cardholderField.getText(), brandField.getText(),
                numberField.getText(), monthCombo.getValue(), yearCombo.getValue(), cvvField.getText(), false, "");
        VaultService.saveItem(item);
        stage.close();
    }

    @FXML
    private void handleCancel() {
        stage.close();
    }
}