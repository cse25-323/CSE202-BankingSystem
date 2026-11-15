package com.cse202.banking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.cse202.banking.controller.LoginController;
import com.cse202.banking.controller.TransactionController;
import com.cse202.banking.dao.AccountDao;
import com.cse202.banking.dao.DatabaseConnection;
import com.cse202.banking.dao.TransactionDao;
import com.cse202.banking.model.Customer;
import org.junit.jupiter.api.Test;


public class BankingIntegrationTest {

    // Test 1: log in, deposit BWP100, then check the database really changed.
    @Test
    public void depositIsSavedInTheDatabase() {
        DatabaseConnection.setupDatabase();
        AccountDao accountDao = new AccountDao();
        TransactionDao transactionDao = new TransactionDao();

        // log in as kabo (LoginController - UserDao - database)
        LoginController loginController = new LoginController();
        boolean loggedIn = loginController.authenticate("kabo", "kabo123");
        assertTrue(loggedIn);

        // what the database holds before the deposit
        double balanceBefore = accountDao.findById("ACC1001").get().getBalance();
        int transactionsBefore = transactionDao.findByAccountNumber("ACC1001").size();

        // deposit (TransactionController -> Account -> AccountDao and TransactionDao)
        TransactionController transactionController = new TransactionController();
        boolean deposited = transactionController.deposit("ACC1001", "100");
        assertTrue(deposited);

        // read the database again: balance is 100 more, and there is 1 more transaction
        double balanceAfter = accountDao.findById("ACC1001").get().getBalance();
        int transactionsAfter = transactionDao.findByAccountNumber("ACC1001").size();
        assertEquals(balanceBefore + 100, balanceAfter, 0.001);
        assertEquals(transactionsBefore + 1, transactionsAfter);
    }

    // Test 2: a savings account refuses a withdrawal, and the database stays the same.
    @Test
    public void savingsAccountRefusesWithdrawal() {
        DatabaseConnection.setupDatabase();
        AccountDao accountDao = new AccountDao();

        LoginController loginController = new LoginController();
        loginController.authenticate("kabo", "kabo123");
        Customer kabo = (Customer) loginController.getLoggedInUser();

        double balanceBefore = accountDao.findById("ACC1001").get().getBalance();

        // ACC1001 is kabo's savings account
        TransactionController transactionController = new TransactionController();
        boolean withdrawn = transactionController.withdraw(kabo, "ACC1001", "50");
        assertFalse(withdrawn);
        assertEquals("Savings accounts do not allow withdrawals.", transactionController.getMessage());

        double balanceAfter = accountDao.findById("ACC1001").get().getBalance();
        assertEquals(balanceBefore, balanceAfter, 0.001);
    }
}