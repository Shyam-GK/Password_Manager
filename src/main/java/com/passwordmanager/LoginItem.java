package com.passwordmanager;

public class LoginItem extends VaultItem {
    private String username;
    private String password;
    private String url;
    private String totp;

    public LoginItem(int userId, String name, String username, String password, String url, String totp, boolean favorite, String notes) {
        super(userId, name, favorite, notes, "login");
        this.username = encrypt(username);
        this.password = encrypt(password);
        this.url = encrypt(url);
        this.totp = encrypt(totp);
    }

    public String getUsername() { return decrypt(username); }
    public void setUsername(String username) { this.username = encrypt(username); }
    public String getPassword() { return decrypt(password); }
    public void setPassword(String password) { this.password = encrypt(password); }
    public String getUrl() { return decrypt(url); }
    public void setUrl(String url) { this.url = encrypt(url); }
    public String getTotp() { return decrypt(totp); }
    public void setTotp(String totp) { this.totp = encrypt(totp); }

    // NO OVERRIDE - Use protected from parent
}