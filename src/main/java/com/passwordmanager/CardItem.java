package com.passwordmanager;

public class CardItem extends VaultItem {
    private String cardholderName;
    private String brand;
    private String cardNumber;
    private int expiryMonth;
    private int expiryYear;
    private String cvv;

    public CardItem() { super(0, "", false, "", "card"); }

    public CardItem(int userId, String name, String cardholderName, String brand, String cardNumber, int expiryMonth, int expiryYear, String cvv, boolean favorite, String notes) {
        super(userId, name, favorite, notes, "card");
        this.cardholderName = encrypt(cardholderName);
        this.brand = encrypt(brand);
        this.cardNumber = encrypt(cardNumber);
        this.expiryMonth = expiryMonth;
        this.expiryYear = expiryYear;
        this.cvv = encrypt(cvv);
    }

    public String getCardholderName() { return decrypt(cardholderName); }
    public void setCardholderName(String cardholderName) { this.cardholderName = encrypt(cardholderName); }
    public String getBrand() { return decrypt(brand); }
    public void setBrand(String brand) { this.brand = encrypt(brand); }
    public String getCardNumber() { return decrypt(cardNumber); }
    public void setCardNumber(String cardNumber) { this.cardNumber = encrypt(cardNumber); }
    public int getExpiryMonth() { return expiryMonth; }
    public void setExpiryMonth(int expiryMonth) { this.expiryMonth = expiryMonth; }
    public int getExpiryYear() { return expiryYear; }
    public void setExpiryYear(int expiryYear) { this.expiryYear = expiryYear; }
    public String getCvv() { return decrypt(cvv); }
    public void setCvv(String cvv) { this.cvv = encrypt(cvv); }
}