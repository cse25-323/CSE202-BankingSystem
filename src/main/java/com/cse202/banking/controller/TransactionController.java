package com.cse202.banking.controller;

import com.cse202.banking.dao.AccountDao;
import com.cse202.banking.dao.TransactionDao;
import com.cse202.banking.model.Account;
import com.cse202.banking.model.Customer;
import com.cse202.banking.model.SavingsAccount;
import com.cse202.banking.model.Transaction;
import java.util.List;
import java.util.Optional;

public class TransactionController {

    private AccountDao accountDao = new AccountDao();
    private TransactionDao transactionDao = new TransactionDao();
    private String message = "";
.
    public boolean deposit(String accountNumber, String amount) {

        
        double value = validateAmount(amount);
        if (value == 0) {
            return false;
        }

        Optional<Account> result = accountDao.findById(accountNumber);
        if (!result.isPresent()) {
            message = "Account " + accountNumber + " was not found.";
            return false;
        }
        Account account = result.get();

        
        account.deposit(value);

        
        saveChanges(account);

        
        message = String.format("BWP %.2f deposited into %s.", value, accountNumber);
        return true;
    }

    
    public boolean withdraw(Customer customer, String accountNumber, String amount) {

        
        double value = validateAmount(amount);
        if (value == 0) {
            return false;
        }

        
        Optional<Account> result = accountDao.findById(accountNumber);
        if (!result.isPresent()) {
            message = "Account " + accountNumber + " was not found.";
            return false;
        }
        Account account = result.get();
        String ownerId = account.getCustomer().getUserId();
        if (!ownerId.equals(customer.getUserId())) {
            message = "You can only withdraw from your own accounts.";
            return false;
        }

        
        boolean allowed = account.withdraw(value);
        if (!allowed) {
            if (account instanceof SavingsAccount) {
                message = "Savings accounts do not allow withdrawals.";
            } else {
                message = "Not enough money in the account. Overdrafts are not allowed.";
            }
            return false;
        }

        
        saveChanges(account);

        message = String.format("BWP %.2f withdrawn from %s.", value, accountNumber);
        return true;
    }

    public String getMessage() {
        return message;
    }

    
    private double validateAmount(String amount) {
        if (amount == null || amount.trim().isEmpty()) {
            message = "Please enter an amount.";
            return 0;
        }
        double value;
        try {
            value = Double.parseDouble(amount.trim());
        } catch (NumberFormatException e) {
            message = "Please enter the amount as a number, e.g. 100.00";
            return 0;
        }
        if (value <= 0) {
            message = "The amount must be more than zero.";
            return 0;
        }
        return value;
    }

    
    private void saveChanges(Account account) {
        accountDao.update(account);
        List<Transaction> list = account.getTransactions();
        transactionDao.save(list.get(list.size() - 1));
    }
}