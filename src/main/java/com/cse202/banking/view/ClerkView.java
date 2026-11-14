package com.cse202.banking.view;

import com.cse202.banking.controller.CustomerController;
import com.cse202.banking.controller.InterestController;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;


public class ClerkView {

    private Stage stage;
    private CustomerController customerController = new CustomerController();
    private InterestController interestController = new InterestController();

    @FXML private ComboBox<String> customerTypeBox;
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private TextField addressField;
    @FXML private TextField firstNameField;
    @FXML private TextField surnameField;
    @FXML private TextField idNumberField;
    @FXML private CheckBox employedCheckBox;
    @FXML private TextField companyNameField;
    @FXML private TextField registrationNumberField;
    @FXML private Label messageLabel;

    public ClerkView(Stage stage) {
        this.stage = stage;
    }

    public void show() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ClerkView.fxml"));
            loader.setController(this);
            Parent root = loader.load();
            customerTypeBox.getItems().addAll("Individual", "Company");
            stage.setTitle("Banking System - Bank Clerk");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    private void onRegisterButtonClick(ActionEvent event) {
        String result = customerController.registerCustomer(
                customerTypeBox.getValue(), usernameField.getText(), passwordField.getText(),
                addressField.getText(), firstNameField.getText(), surnameField.getText(),
                idNumberField.getText(), employedCheckBox.isSelected(),
                companyNameField.getText(), registrationNumberField.getText());
        messageLabel.setText(result);
    }

    @FXML
    private void onPayInterestButtonClick(ActionEvent event) {
        messageLabel.setText(interestController.payMonthlyInterest());
    }

    @FXML
    private void onLogoutButtonClick(ActionEvent event) {
        new LoginView(stage).show();
    }
}