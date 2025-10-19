package com.passwordmanager;

public class SSHKeyItem extends VaultItem {
    private String privateKey, publicKey, host;

    public SSHKeyItem() { super(0, "", false, "", "ssh_key"); }

    public SSHKeyItem(int userId, String name, String privateKey, String publicKey, String host, boolean favorite, String notes) {
        super(userId, name, favorite, notes, "ssh_key");
        this.privateKey = encrypt(privateKey);
        this.publicKey = encrypt(publicKey);
        this.host = encrypt(host);
    }

    public String getPrivateKey() { return decrypt(privateKey); }
    public void setPrivateKey(String privateKey) { this.privateKey = encrypt(privateKey); }
    public String getPublicKey() { return decrypt(publicKey); }
    public void setPublicKey(String publicKey) { this.publicKey = encrypt(publicKey); }
    public String getHost() { return decrypt(host); }
    public void setHost(String host) { this.host = encrypt(host); }
}