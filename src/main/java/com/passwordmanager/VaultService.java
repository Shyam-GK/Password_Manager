package com.passwordmanager;

import java.sql.*;

public class VaultService {
    private static final String DB_URL = "jdbc:sqlite:passwords.db";

    public static void saveItem(VaultItem item) {
        try {
            Class.forName("org.sqlite.JDBC");
            Connection conn = DriverManager.getConnection(DB_URL);
            String sql = "INSERT INTO vault_items (user_id, name, type, favorite, notes) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, item.getUserId());
            stmt.setString(2, item.getName());
            stmt.setString(3, item.getType());
            stmt.setBoolean(4, item.isFavorite());
            stmt.setString(5, item.getNotes());
            stmt.executeUpdate();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}