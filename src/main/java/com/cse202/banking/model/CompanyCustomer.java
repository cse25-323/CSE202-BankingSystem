package com.cse202.banking.model;

public class CompanyCustomer extends Customer{
    private String companyName;
    private String registrationNumber;


public CompanyCustomer( String userId,String username,String password, String address,String companyName,String registrationNumber){
    super(userId, username, password, address);
    this.companyName = companyName;
    this.registrationNumber = registrationNumber;
}

public String getCompanyName(){
    return companyName;
}

public void setCompanyName(String companyName){
    this.companyName = companyName;
}

public String getRegistrationNumber(){
    return registrationNumber;
}

public void setRegistrationNumber(String registrationNumber){
    this.registrationNumber = registrationNumber;
}

@Override 
public String getDisplayName(){
    return companyName;
}

@Override 
public boolean canOpenChequeAccount(){
    return false;
}
  }













