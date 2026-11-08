package com.cse202.banking.model;

import java.util.*;
import java.time.LocalDate;

public abstract class Account{
    private String accountNumber;
    private double balance;
    private String branch;
    private Customer customer;
    private List <Transaction> transactions;
    private AccountStatus status;


public Account(String accountNumber,Customer customer){
    this.accountNumber = accountNumber;
    this.customer = customer;
    this.balance = 0.0;
    this.branch="Main Branch";
    this.status = AccountStatus.EMPTY;
    this.transactions = new ArrayList<>();
}

public String getAccountNumber(){
    return accountNumber;
}

public void setAccountNumber(String accountNumber){
    this.accountNumber = accountNumber;
}

public double getBalance() {
   return balance;
 } 

 public void setBalance(double balance){
    this.balance = balance;
 }

 public String getBranch(){
    return branch;
 }

 public void setBranch(String branch){
      this.branch = branch; 
 }
 
 public AccountStatus getStatus(){
    return status;
 }

 public void setStatus(AccountStatus status){
    this.status = status;
 }

 public Customer getCustomer(){
    return customer;
 }

public List<Transaction> getTransactions(){
return transactions;
}

public void addTransaction(Transaction transaction){
    transactions.add(transaction);
}

public void deposit(double amount){
    deposit(amount,"deposit");
}

public void deposit(double amount,String description){
    balance = balance + amount;
    status = AccountStatus.FUNDED;

    String id = accountNumber + "-" +(transactions.size() + 1);
    String today = LocalDate.now().toString();
    addTransaction(new Transaction(id, "DEPOSIT", amount, today,balance, description));
    }

    public boolean withdraw(double amount){
        if (amount > balance){
            return false;
        }
        balance = balance - amount;
        if (balance==0){
            status = AccountStatus.EMPTY;
        }
        String id = accountNumber + "-" +(transactions.size() +1);
        String today = LocalDate.now().toString();
        addTransaction(new Transaction(id,"WITHDRAWAL", amount,today,balance, "WITHDRAWAL"));
        return true;
}

public abstract String getAccountType();
}      