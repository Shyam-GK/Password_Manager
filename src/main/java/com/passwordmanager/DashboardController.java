package com.passwordmanager;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.Modality;
import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;

public class DashboardController {
    @FXML private TableView<VaultItem> vaultTable;
    @FXML private Button addLoginBtn, addCardBtn, addIdentityBtn, addNoteBtn, addSSHBtn;
    @FXML private TextField searchField;


    private int userId;
    private Stage stage;

    public void setUserId(int userId) { this.userId = userId; }
    public void setStage(Stage stage) { this.stage = stage; }

    public void initialize() {
        loadVaultItems();
    }

    private void loadVaultItems() {
        try {
            SecretKeySpec key = new SecretKeySpec("MySecretKey12345".getBytes(), "AES");
            // Load items from database
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleAddLogin() throws IOException {
        SecretKeySpec key = new SecretKeySpec("MySecretKey12345".getBytes(), "AES");
        showAddDialog("/add_login.fxml", "Add Login");
    }

    @FXML
    private void handleAddCard() throws IOException {
        SecretKeySpec key = new SecretKeySpec("MySecretKey12345".getBytes(), "AES");
        showAddDialog("/add_card.fxml", "Add Card");
    }

    @FXML
    private void handleAddIdentity() throws IOException {
        SecretKeySpec key = new SecretKeySpec("MySecretKey12345".getBytes(), "AES");
        showAddDialog("/add_identity.fxml", "Add Identity");
    }

    @FXML
    private void handleAddNote() throws IOException {
        SecretKeySpec key = new SecretKeySpec("MySecretKey12345".getBytes(), "AES");
        showAddDialog("/add_note.fxml", "Add Note");
    }

    @FXML
    private void handleAddSSH() throws IOException {
        SecretKeySpec key = new SecretKeySpec("MySecretKey12345".getBytes(), "AES");
        showAddDialog("/add_ssh_key.fxml", "Add SSH Key");
    }

    private void showAddDialog(String fxml, String title) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
        Parent root = loader.load();
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setScene(new Scene(root));
        dialog.setTitle(title);

        // Set userId and stage for controller
        if (fxml.contains("login")) {
            AddLoginController controller = loader.getController();
            controller.setUserId(userId);
            controller.setStage(dialog);
        } else if (fxml.contains("card")) {
            AddCardController controller = loader.getController();
            controller.setUserId(userId);
            controller.setStage(dialog);
        } else if (fxml.contains("identity")) {
            AddIdentityController controller = loader.getController();
            controller.setUserId(userId);
            controller.setStage(dialog);
        } else if (fxml.contains("note")) {
            AddNoteController controller = loader.getController();
            controller.setUserId(userId);
            controller.setStage(dialog);
        } else if (fxml.contains("ssh")) {
            AddSSHKeyController controller = loader.getController();
            controller.setUserId(userId);
            controller.setStage(dialog);
        }

        dialog.showAndWait();
        loadVaultItems(); // Refresh table
    }
    @FXML
    private void handleSearchItems() {
        // TODO: filter vaultTable based on searchField.getText()
        System.out.println("Searching: " + searchField.getText());
    }

    @FXML
    private void editItem() {
        System.out.println("Edit item clicked");
    }

    @FXML
    private void deleteItem() {
        System.out.println("Delete item clicked");
    }

    @FXML
    private void shareItem() {
        System.out.println("Share item clicked");
    }

}