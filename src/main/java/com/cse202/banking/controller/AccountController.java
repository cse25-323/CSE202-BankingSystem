package com.cse202.banking.controller;

import com.cse202.banking.dao.AccountDao;
import com.cse202.banking.dao.TransactionDao;
import com.cse202.banking.model.Account;
import com.cse202.banking.model.ChequeAccount;
import com.cse202.banking.model.Customer;
import com.cse202.banking.model.InvestmentAccount;
import com.cse202.banking.model.SavingsAccount;
import com.cse202.banking.model.Transaction;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class AccountController {

    private AccountDao accountDao = new AccountDao();
    private TransactionDao transactionDao = new TransactionDao();

    public String openAccount(Customer customer, String type, String openingDeposit,
                              String companyName, String companyAddress) {

       
        if (type == null) {
            return "Please choose an account type.";
        }

  
        double amount = readAmount(openingDeposit);
        if (amount < 0) {
            return "Please enter the opening deposit as a number, e.g. 500.00";
        }

      
        String problem = checkOpeningRules(customer, type, amount, companyName, companyAddress);
        if (problem != null) {
            return problem;
        }

        
        String accountNumber = "ACC" + (1000 + accountDao.findAll().size() + 1);   // e.g. ACC1008
        Account account = createAccount(type, accountNumber, customer, companyName, companyAddress);
        customer.addAccount(account);
        accountDao.save(account);

        
        if (amount > 0) {
            account.deposit(amount, "Opening deposit");
            accountDao.update(account);
            List<Transaction> list = account.getTransactions();
            transactionDao.save(list.get(list.size() - 1));   
        }
        return account.getAccountType() + " account " + accountNumber + " opened.";
    }

    
    public List<Account> getAccounts(Customer customer) {
        return accountDao.findByCustomerId(customer.getUserId());
    }

  
    public List<Transaction> getHistory(Customer customer, String accountNumber) {
        Optional<Account> result = accountDao.findById(accountNumber);
        if (result.isPresent()) {
            Account account = result.get();
            String ownerId = account.getCustomer().getUserId();
            if (ownerId.equals(customer.getUserId())) {
                return account.getTransactions();
            }
        }
        return new ArrayList<>();   
    }
    
    private double readAmount(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }
        try {
            double amount = Double.parseDouble(text.trim());
            if (amount < 0) {
                return -1;
            }
            return amount;
        } catch (NumberFormatException e) {
            return -1;
        }
    }


    private String checkOpeningRules(Customer customer, String type, double amount,
                                     String companyName, String companyAddress) {
       
        if (type.equals("Investment") && amount < 500) {
            return "An investment account needs an opening deposit of at least BWP500.00.";
        }
        
        if (type.equals("Cheque")) {
            if (!customer.canOpenChequeAccount()) {
                return "Only an employed individual can open a cheque account.";
            }
            if (isEmpty(companyName) || isEmpty(companyAddress)) {
                return "Please enter your employer's company name and address.";
            }
        }
        return null;
    }

  
    private Account createAccount(String type, String accountNumber, Customer customer,
                                  String companyName, String companyAddress) {
        if (type.equals("Savings")) {
            return new SavingsAccount(accountNumber, customer);
        } else if (type.equals("Investment")) {
            return new InvestmentAccount(accountNumber, customer);
        } else {
            return new ChequeAccount(accountNumber, customer, companyName, companyAddress);
        }
    }

    private boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }
}