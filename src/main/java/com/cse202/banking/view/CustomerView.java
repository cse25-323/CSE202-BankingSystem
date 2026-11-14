package com.cse202.banking.view;

import com.cse202.banking.controller.AccountController;
import com.cse202.banking.controller.TransactionController;
import com.cse202.banking.model.Account;
import com.cse202.banking.model.Customer;
import com.cse202.banking.model.Transaction;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;


public class CustomerView {

    private Stage stage;
    private Customer customer;
    private AccountController accountController = new AccountController();
    private TransactionController transactionController = new TransactionController();

    @FXML private Label welcomeLabel;
    @FXML private ListView<String> accountsList;
    @FXML private ComboBox<String> accountTypeBox;
    @FXML private TextField openingDepositField;
    @FXML private TextField employerNameField;
    @FXML private TextField employerAddressField;
    @FXML private TextField accountNumberField;
    @FXML private TextField amountField;
    @FXML private Label messageLabel;
    @FXML private ListView<String> historyList;

    public CustomerView(Stage stage, Customer customer) {
        this.stage = stage;
        this.customer = customer;
    }

    public void show() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("CustomerView.fxml"));
            loader.setController(this);
            Parent root = loader.load();
            welcomeLabel.setText("Welcome, " + customer.getDisplayName());
            accountTypeBox.getItems().addAll("Savings", "Investment", "Cheque");
            showAccounts();
            stage.setTitle("Banking System - My Accounts");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    private void onOpenAccountButtonClick(ActionEvent event) {
        String result = accountController.openAccount(customer, accountTypeBox.getValue(),
                openingDepositField.getText(), employerNameField.getText(), employerAddressField.getText());
        messageLabel.setText(result);
        showAccounts();
    }

    
    @FXML
    private void onDepositButtonClick(ActionEvent event) {
        transactionController.deposit(accountNumberField.getText(), amountField.getText());
        displaySuccessMessage();
    }

    @FXML
    private void onWithdrawButtonClick(ActionEvent event) {
        transactionController.withdraw(customer, accountNumberField.getText(), amountField.getText());
        displaySuccessMessage();
    }

    @FXML
    private void onHistoryButtonClick(ActionEvent event) {
        historyList.getItems().clear();
        for (Transaction t : accountController.getHistory(customer, accountNumberField.getText())) {
            historyList.getItems().add(String.format("%s  %-10s  BWP %10.2f   balance BWP %.2f   %s",
                    t.getDate(), t.getType(), t.getAmount(), t.getBalanceAfter(), t.getDescription()));
        }
        if (historyList.getItems().isEmpty()) {
            messageLabel.setText("No history found for that account number.");
        }
    }

    @FXML
    private void onLogoutButtonClick(ActionEvent event) {
        new LoginView(stage).show();
    }

    
    private void displaySuccessMessage() {
        messageLabel.setText(transactionController.getMessage());
        showAccounts();
    }

    private void showAccounts() {
        accountsList.getItems().clear();
        for (Account a : accountController.getAccounts(customer)) {
            accountsList.getItems().add(String.format("%s   %-10s   BWP %.2f", a.getAccountNumber(),
                    a.getAccountType(), a.getBalance()));
        }
    }
}