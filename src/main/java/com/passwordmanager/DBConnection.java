package com.passwordmanager;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {
    private static final String URL = "jdbc:h2:./password_manager.db;DB_CLOSE_ON_EXIT=FALSE";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void initDatabase() {
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE IF NOT EXISTS users (id INT AUTO_INCREMENT PRIMARY KEY, first_name VARCHAR(100), last_name VARCHAR(100), email VARCHAR(150) UNIQUE, password_hash VARCHAR(255), salt BLOB, role VARCHAR(20) DEFAULT 'student', created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP);");
            stmt.execute("CREATE TABLE IF NOT EXISTS face_data (id INT AUTO_INCREMENT PRIMARY KEY, user_id INT NOT NULL, face_vector BLOB, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE);");
            stmt.execute("CREATE TABLE IF NOT EXISTS fingerprint_data (id INT AUTO_INCREMENT PRIMARY KEY, user_id INT NOT NULL, fingerprint_template BLOB, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE);");
            stmt.execute("CREATE TABLE IF NOT EXISTS sessions (id INT AUTO_INCREMENT PRIMARY KEY, user_id INT NOT NULL, token VARCHAR(512) NOT NULL, expires_at TIMESTAMP NOT NULL, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE);");
            stmt.execute("CREATE TABLE IF NOT EXISTS audit_logs (id INT AUTO_INCREMENT PRIMARY KEY, user_id INT, action VARCHAR(255) NOT NULL, ip_address VARCHAR(50), created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL);");
            stmt.execute("CREATE TABLE IF NOT EXISTS folders (id INT AUTO_INCREMENT PRIMARY KEY, user_id INT NOT NULL, name VARCHAR(255) NOT NULL, FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE);");
            stmt.execute("CREATE TABLE IF NOT EXISTS vault_items (id INT AUTO_INCREMENT PRIMARY KEY, user_id INT NOT NULL, folder_id INT, type ENUM('login', 'card', 'identity', 'note', 'ssh_key') NOT NULL, name VARCHAR(255) NOT NULL, favorite BOOLEAN DEFAULT FALSE, notes TEXT, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP, FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE, FOREIGN KEY (folder_id) REFERENCES folders(id) ON DELETE SET NULL);");
            stmt.execute("CREATE TABLE IF NOT EXISTS vault_logins (id INT AUTO_INCREMENT PRIMARY KEY, vault_item_id INT NOT NULL, username VARCHAR(255), password VARCHAR(255), url VARCHAR(500), totp VARCHAR(255), FOREIGN KEY (vault_item_id) REFERENCES vault_items(id) ON DELETE CASCADE);");
            stmt.execute("CREATE TABLE IF NOT EXISTS vault_cards (id INT AUTO_INCREMENT PRIMARY KEY, vault_item_id INT NOT NULL, cardholder_name VARCHAR(100), brand VARCHAR(50), card_number VARCHAR(255), expiry_month INT, expiry_year INT, cvv VARCHAR(10), FOREIGN KEY (vault_item_id) REFERENCES vault_items(id) ON DELETE CASCADE);");
            stmt.execute("CREATE TABLE IF NOT EXISTS vault_identities (id INT AUTO_INCREMENT PRIMARY KEY, vault_item_id INT NOT NULL, title VARCHAR(50), first_name VARCHAR(100), middle_name VARCHAR(100), last_name VARCHAR(100), username VARCHAR(255), company VARCHAR(255), ssn VARCHAR(255), passport_number VARCHAR(255), license_number VARCHAR(255), email VARCHAR(255), phone VARCHAR(50), address1 TEXT, address2 TEXT, city VARCHAR(100), state VARCHAR(50), postal_code VARCHAR(20), country VARCHAR(100), FOREIGN KEY (vault_item_id) REFERENCES vault_items(id) ON DELETE CASCADE);");
            stmt.execute("CREATE TABLE IF NOT EXISTS vault_notes (id INT AUTO_INCREMENT PRIMARY KEY, vault_item_id INT NOT NULL, note_text TEXT, FOREIGN KEY (vault_item_id) REFERENCES vault_items(id) ON DELETE CASCADE);");
            stmt.execute("CREATE TABLE IF NOT EXISTS vault_ssh_keys (id INT AUTO_INCREMENT PRIMARY KEY, vault_item_id INT NOT NULL, private_key TEXT, public_key TEXT, host VARCHAR(255), FOREIGN KEY (vault_item_id) REFERENCES vault_items(id) ON DELETE CASCADE);");
        } catch (SQLException e) {
            System.err.println("Database initialization failed: " + e.getMessage());
        }
    }
}