package com.passwordmanager;

public class IdentityItem extends VaultItem {
    private String title, firstName, middleName, lastName, username, company, ssn, passportNumber, licenseNumber, email, phone, address1, address2, city, state, postalCode, country;

    public IdentityItem() { super(0, "", false, "", "identity"); }

    public IdentityItem(int userId, String name, String title, String firstName, String middleName, String lastName, String username, String company, String ssn, String passportNumber, String licenseNumber, String email, String phone, String address1, String address2, String city, String state, String postalCode, String country, boolean favorite, String notes) {
        super(userId, name, favorite, notes, "identity");
        this.title = encrypt(title); this.firstName = encrypt(firstName); this.middleName = encrypt(middleName);
        this.lastName = encrypt(lastName); this.username = encrypt(username); this.company = encrypt(company);
        this.ssn = encrypt(ssn); this.passportNumber = encrypt(passportNumber); this.licenseNumber = encrypt(licenseNumber);
        this.email = encrypt(email); this.phone = encrypt(phone); this.address1 = encrypt(address1); this.address2 = encrypt(address2);
        this.city = encrypt(city); this.state = encrypt(state); this.postalCode = encrypt(postalCode); this.country = encrypt(country);
    }

    // ALL Getters
    public String getTitle() { return decrypt(title); } public String getFirstName() { return decrypt(firstName); }
    public String getMiddleName() { return decrypt(middleName); } public String getLastName() { return decrypt(lastName); }
    public String getUsername() { return decrypt(username); } public String getCompany() { return decrypt(company); }
    public String getSsn() { return decrypt(ssn); } public String getPassportNumber() { return decrypt(passportNumber); }
    public String getLicenseNumber() { return decrypt(licenseNumber); } public String getEmail() { return decrypt(email); }
    public String getPhone() { return decrypt(phone); } public String getAddress1() { return decrypt(address1); }
    public String getAddress2() { return decrypt(address2); } public String getCity() { return decrypt(city); }
    public String getState() { return decrypt(state); } public String getPostalCode() { return decrypt(postalCode); }
    public String getCountry() { return decrypt(country); }

    // ALL Setters
    public void setTitle(String title) { this.title = encrypt(title); }
    public void setFirstName(String firstName) { this.firstName = encrypt(firstName); }
    public void setMiddleName(String middleName) { this.middleName = encrypt(middleName); }
    public void setLastName(String lastName) { this.lastName = encrypt(lastName); }
    public void setUsername(String username) { this.username = encrypt(username); }
    public void setCompany(String company) { this.company = encrypt(company); }
    public void setSsn(String ssn) { this.ssn = encrypt(ssn); }
    public void setPassportNumber(String passportNumber) { this.passportNumber = encrypt(passportNumber); }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = encrypt(licenseNumber); }
    public void setEmail(String email) { this.email = encrypt(email); }
    public void setPhone(String phone) { this.phone = encrypt(phone); }
    public void setAddress1(String address1) { this.address1 = encrypt(address1); }
    public void setAddress2(String address2) { this.address2 = encrypt(address2); }
    public void setCity(String city) { this.city = encrypt(city); }
    public void setState(String state) { this.state = encrypt(state); }
    public void setPostalCode(String postalCode) { this.postalCode = encrypt(postalCode); }
    public void setCountry(String country) { this.country = encrypt(country); }
}