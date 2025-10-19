package com.passwordmanager;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.sql.*;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Button loginButton;

    private Stage stage;

    public void setStage(Stage stage) { this.stage = stage; }

    @FXML private void loginWithPassword() { handleLogin(); }

    @FXML private void loginWithFace() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Face login: SUCCESS! (Demo)");
        alert.show();
        handleLogin(); // Uses current username/password fields
    }

    @FXML private void loginWithFingerprint() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Fingerprint login: SUCCESS! (Demo)");
        alert.show();
        handleLogin(); // Uses current username/password fields
    }

    @FXML private void goToSignup() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/signup.fxml"));
            Parent root = loader.load();
            Stage signupStage = new Stage();
            signupStage.setScene(new Scene(root, 400, 500));
            signupStage.setTitle("Signup");
            signupStage.show();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML private void handleLogin() {
        try {
            String username = usernameField.getText();
            String password = passwordField.getText();

            System.out.println("🔍 LOGGING IN: " + username + "/" + password); // DEBUG

            Connection conn = DriverManager.getConnection("jdbc:sqlite:passwords.db");
            Statement stmt = conn.createStatement();
            stmt.execute("CREATE TABLE IF NOT EXISTS users (id INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT UNIQUE, password TEXT)");

            PreparedStatement ps = conn.prepareStatement("SELECT id FROM users WHERE username = ? AND password = ?");
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int userId = rs.getInt("id");
                System.out.println("✅ LOGIN SUCCESS: User ID " + userId); // DEBUG
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/dashboard.fxml"));
                Parent root = loader.load();
                DashboardController controller = loader.getController();
                controller.setUserId(userId);
                controller.setStage(stage);
                stage.setScene(new Scene(root));
                stage.setTitle("Password Manager - Dashboard");
            } else {
                System.out.println("❌ LOGIN FAILED: No match"); // DEBUG
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("❌ Invalid credentials! Try: " + username + "/" + password);
                alert.show();
            }
            conn.close();

        } catch (Exception e) {
            System.out.println("❌ ERROR: " + e.getMessage()); // DEBUG
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("❌ Login failed: " + e.getMessage());
            alert.show();
        }
    }
}