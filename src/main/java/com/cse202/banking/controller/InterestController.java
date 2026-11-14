package com.cse202.banking.controller;

import com.cse202.banking.dao.AccountDao;
import com.cse202.banking.dao.TransactionDao;
import com.cse202.banking.model.Account;
import com.cse202.banking.model.AccountStatus;
import com.cse202.banking.model.InterestBearing;
import com.cse202.banking.model.Transaction;
import java.util.List;

public class InterestController{
    private AccountDao accountDao = new AccountDao ();
    private TransactionDao transactionDao = new TransactionDao ();


public String payMonthlyInterest(){
    int count = 0 ;
    for (Account account: accountDao.findAll()){
        if(account instanceof InterestBearing && account.getStatus() == AccountStatus.FUNDED){
            InterestBearing interestAccount = (InterestBearing) account;
            interestAccount.payInterest();
            accountDao.update(account);
            List<Transaction> list = account.getTransactions();
            transactionDao.save(list.get(list.size()-1));
            count++;
        }
    }
    return "Monthly interest paid on"+ count + " account(s).";
   }
}

