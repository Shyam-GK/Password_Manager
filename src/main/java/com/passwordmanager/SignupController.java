package com.passwordmanager;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.sql.*;

public class SignupController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Button signupButton;

    @FXML
    private void handleSignup() {
        try {
            String username = usernameField.getText();
            String password = passwordField.getText();

            System.out.println("🔥 CREATING: " + username); // CONSOLE DEBUG

            // ✅ FIXED: PROPER JDBC!
            Connection conn = DriverManager.getConnection("jdbc:sqlite:passwords.db");
            Statement stmt = conn.createStatement();
            stmt.execute("CREATE TABLE IF NOT EXISTS users (id INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT UNIQUE, password TEXT)");

            PreparedStatement ps = conn.prepareStatement("INSERT INTO users (username, password) VALUES (?, ?)");
            ps.setString(1, username);
            ps.setString(2, password);
            ps.executeUpdate();

            conn.close();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("✅ Account created! Login: " + username + "/" + password);
            alert.show();

            Stage stage = (Stage) signupButton.getScene().getWindow();
            stage.close();

            System.out.println("✅ USER SAVED!"); // CONSOLE DEBUG

        } catch (Exception e) {
            System.out.println("❌ ERROR: " + e.getMessage()); // CONSOLE DEBUG
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("❌ Failed: " + e.getMessage());
            alert.show();
        }
    }

    @FXML
    private void cancelSignup() {
        Stage stage = (Stage) signupButton.getScene().getWindow();
        stage.close();
    }
}