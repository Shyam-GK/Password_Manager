package com.passwordmanager;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class AddNoteController {
    @FXML private TextField nameField;
    @FXML private TextArea noteTextArea;
    @FXML private Button saveButton, cancelButton;

    private int userId;
    private Stage stage;

    public void setUserId(int userId) { this.userId = userId; }
    public void setStage(Stage stage) { this.stage = stage; }

    @FXML
    private void handleSave() {
        NoteItem item = new NoteItem(userId, nameField.getText(), noteTextArea.getText(), false, "");
        VaultService.saveItem(item);
        stage.close();
    }

    @FXML
    private void handleCancel() {
        stage.close();
    }
}