package com.cse202.banking.model ;

public class ChequeAccount extends Account{
    private String companyName;
    private String companyAddress;

public ChequeAccount( String accountNumber, Customer customer, String companyName,String companyAddress){
    super(accountNumber, customer);
    this.companyName = companyName;
    this.companyAddress = companyAddress;
    }

public String getCompanyName(){
    return companyName;
}

public void setCompanyName(String companyName){
    this.companyName = companyName;
}

public String getCompanyAddress(){
    return companyAddress;
}

public void setCompanyAddress (String companyAddress){
    this.companyAddress = companyAddress;
}

@Override
public String getAccountType(){
return "cheque";
}

}