package com.cse202.banking.model;

public class Transaction {
    private String transactionId;
    private String type;
    private double amount;
    private String date;
    private double balanceAfter;
    private String description;

public Transaction(String transactionid, String type, double amount, String date, double balanceAfter,String description){
    this.transactionId = transactionid;
    this.type = type;
    this.amount = amount;
    this.date = date;
    this.balanceAfter = balanceAfter;
    this.description = description;
}

public String getTransactionId(){
    return transactionId;
}

public String getType(){
    return type;
}

public void setType(String type){
    this.type = type;
}

public double getAmount(){
    return amount;
}

public void  setAmount( double amount){
    this.amount = amount;

}

public String getDate(){
    return date;
}

public void setDate(String Date){
    this.date = date;
}

public double getBalanceAfter(){
    return balanceAfter;
}

public void setBalanceAfter(double balanceAfter){
    this.balanceAfter = balanceAfter;
}

public String getDescription(){
    return description;
}

public void setDescription(String description){
    this.description = description;
}
 }