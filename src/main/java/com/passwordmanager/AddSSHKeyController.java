package com.passwordmanager;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class AddSSHKeyController {
    @FXML private TextField nameField, hostField;
    @FXML private TextArea privateKeyArea, publicKeyArea;
    @FXML private Button saveButton, cancelButton;

    private int userId;
    private Stage stage;

    public void setUserId(int userId) { this.userId = userId; }
    public void setStage(Stage stage) { this.stage = stage; }

    @FXML
    private void handleSave() {
        SSHKeyItem item = new SSHKeyItem(userId, nameField.getText(), privateKeyArea.getText(), publicKeyArea.getText(), hostField.getText(), false, "");
        VaultService.saveItem(item);
        stage.close();
    }

    @FXML
    private void handleCancel() {
        stage.close();
    }
}