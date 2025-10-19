package com.passwordmanager;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class AddLoginController {

    @FXML private TextField nameField, usernameField, urlField, totpField;
    @FXML private PasswordField passwordField;
    @FXML private TextArea notesField;
    @FXML private CheckBox favoriteCheck;
    @FXML private Button saveButton, cancelButton;

    private int userId;
    private Stage stage;

    public void setUserId(int userId) { this.userId = userId; }
    public void setStage(Stage stage) { this.stage = stage; }

    @FXML
    private void handleSave(ActionEvent event) {
        LoginItem item = new LoginItem(
                userId,
                nameField.getText(),
                usernameField.getText(),
                passwordField.getText(),
                urlField.getText(),
                totpField.getText(),
                favoriteCheck.isSelected(),
                notesField.getText()
        );
        VaultService.saveItem(item);
        if (stage != null) stage.close();
    }

    @FXML
    private void handleCancel(ActionEvent event) {
        if (stage != null) stage.close();
    }

    @FXML
    private void generatePassword(ActionEvent event) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 12; i++) {
            sb.append(chars.charAt((int) (Math.random() * chars.length())));
        }
        passwordField.setText(sb.toString());
    }
}
