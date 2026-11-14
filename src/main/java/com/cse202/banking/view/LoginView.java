package com.cse202.banking.view;

import com.cse202.banking.controller.LoginController;
import com.cse202.banking.model.Customer;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;


public class LoginView {

    private Stage stage;
    private LoginController loginController = new LoginController();

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label messageLabel;

    public LoginView(Stage stage) {
        this.stage = stage;
    }

    public void show() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("LoginView.fxml"));
            loader.setController(this);
            Parent root = loader.load();
            stage.setTitle("Banking System - Log in");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    private void onLoginButtonClick(ActionEvent event) {
        boolean success = loginController.authenticate(usernameField.getText(), passwordField.getText());
        if (success) {
            displaySuccessMessage();
        } else {
            displayErrorMessage();
        }
    }
    
    private void displaySuccessMessage() {
        if (loginController.isClerk()) {
            new ClerkView(stage).show();
        } else {
            new CustomerView(stage, (Customer) loginController.getLoggedInUser()).show();
        }
    }

    private void displayErrorMessage() {
        messageLabel.setText("Wrong username or password.");
    }
}