package com.cse202.banking.model;

public class IndividualCustomer extends Customer{
    private String firstName;
    private String surname;
    private String idNumber;
    private boolean employed;

    public IndividualCustomer(String userId, String username,String password, String address, String firstName, String surname, String idNumber,boolean employed){
        super(userId, username, password, address);
        this.firstName = firstName;
        this.surname = surname;
        this.idNumber = idNumber;
        this.employed = employed;
    }

    public String getFirstName(){
        return  firstName;
    }

    public  void setFirstName(String firstName){
      this.firstName = firstName;
}

public String getSurname(){
    return surname;
}

public void setSurname(String surname){
    this.surname = surname;
}

public String getIdNumber(){
    return idNumber;
}

public void setIdNumber(String idNumber){
    this.idNumber = idNumber;
}

public boolean getEmployed(){
    return employed;
}

public void setEmployed(boolean employed){
    this.employed = employed;
}

@Override 
public String getDisplayName(){
    return firstName +" " + surname;
}

@Override 
public boolean canOpenChequeAccount(){
    return employed;
}
 }
