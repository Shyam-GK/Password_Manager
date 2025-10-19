package com.passwordmanager;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class AddIdentityController {
    @FXML private TextField nameField, titleField, firstNameField, middleNameField, lastNameField, usernameField, companyField, ssnField, passportField, licenseField, emailField, phoneField, address1Field, address2Field, cityField, stateField, postalCodeField, countryField;
    @FXML private Button saveButton, cancelButton;

    private int userId;
    private Stage stage;

    public void setUserId(int userId) { this.userId = userId; }
    public void setStage(Stage stage) { this.stage = stage; }

    @FXML
    private void handleSave() {
        IdentityItem item = new IdentityItem();
        item.setUserId(userId);
        item.setName(nameField.getText());
        item.setTitle(titleField.getText());
        item.setFirstName(firstNameField.getText());
        item.setMiddleName(middleNameField.getText());
        item.setLastName(lastNameField.getText());
        item.setUsername(usernameField.getText());
        item.setCompany(companyField.getText());
        item.setSsn(ssnField.getText());
        item.setPassportNumber(passportField.getText());
        item.setLicenseNumber(licenseField.getText());
        item.setEmail(emailField.getText());
        item.setPhone(phoneField.getText());
        item.setAddress1(address1Field.getText());
        item.setAddress2(address2Field.getText());
        item.setCity(cityField.getText());
        item.setState(stateField.getText());
        item.setPostalCode(postalCodeField.getText());
        item.setCountry(countryField.getText());
        VaultService.saveItem(item);
        stage.close();
    }

    @FXML
    private void handleCancel() {
        stage.close();
    }
}