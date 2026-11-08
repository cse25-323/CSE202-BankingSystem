package com.cse202.banking.model;

import java.util.*;

public abstract class Customer extends User {
    private String address;
    private List <Account> accounts;


public Customer(String userId,String username,String password, String address){
    super(userId, username,password);
    this.address = address;
    this.accounts = new ArrayList<>();
}

public String getAddress(){
    return address;
}

public void setAddress(String address){
    this.address= address;
}

public List <Account> getAccounts(){
    return accounts;
}

public void addAccount(Account account){
    accounts.add(account);
}

public abstract String getDisplayName();

public abstract boolean canOpenChequeAccount();

}
