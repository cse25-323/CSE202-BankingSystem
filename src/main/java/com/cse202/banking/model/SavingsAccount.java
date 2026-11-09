package com.cse202.banking.model;

import java.time.LocalDate;

public class SavingsAccount extends Account implements InterestBearing{
    private double interestRate;

    public SavingsAccount(String accountNumber,Customer customer){
        super(accountNumber, customer);
        this.interestRate = 0.0005;
    }
    public double getInterestRate(){
        return interestRate;
    }
    public void setInterestRate(double interestRate){
        this.interestRate = interestRate;
    }

    @Override 
    public boolean withdraw(double amount){
        return false;
    }

    @Override 
    public double calculateInterest(){
        double interest = getBalance() * interestRate;
        return Math.round(interest * 100) / 100.0;
    }

    @Override
    public void payInterest(){
        if(getStatus() == AccountStatus.FUNDED){
            double interest = calculateInterest();
            setBalance(getBalance()+ interest);
            String id = getAccountNumber() + "-" +(getTransactions().size()+1);
            String today = LocalDate.now().toString();
            addTransaction(new Transaction(id, "INTEREST",interest,today, getBalance(),"Monthly interest"));

        }
    }
    @Override 
    public String getAccountType(){
        return "Savings";
    }
}