package com.passwordmanager;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public abstract class VaultItem {
    protected int id;
    protected int userId;
    protected String name;
    protected boolean favorite;
    protected String notes;
    protected String type;

    public VaultItem(int userId, String name, boolean favorite, String notes, String type) {
        this.userId = userId;
        this.name = encrypt(name);
        this.favorite = favorite;
        this.notes = encrypt(notes);
        this.type = type;
    }

    protected String encrypt(String data) {
        try {
            SecretKeySpec key = new SecretKeySpec("MySecretKey12345".getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, key);
            byte[] encrypted = cipher.doFinal(data.getBytes());
            return Base64.getEncoder().encodeToString(encrypted);
        } catch (Exception e) {
            return data;
        }
    }

    protected String decrypt(String encryptedData) {
        try {
            SecretKeySpec key = new SecretKeySpec("MySecretKey12345".getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE, key);
            byte[] decrypted = cipher.doFinal(Base64.getDecoder().decode(encryptedData));
            return new String(decrypted);
        } catch (Exception e) {
            return encryptedData;
        }
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getName() { return decrypt(name); }
    public void setName(String name) { this.name = encrypt(name); }
    public boolean isFavorite() { return favorite; }
    public void setFavorite(boolean favorite) { this.favorite = favorite; }
    public String getNotes() { return decrypt(notes); }
    public void setNotes(String notes) { this.notes = encrypt(notes); }
    public String getType() { return type; }
}