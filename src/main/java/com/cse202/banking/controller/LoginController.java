package com.cse202.banking.controller;

import com.cse202.banking.dao.UserDao;
import com.cse202.banking.model.BankClerk;
import com.cse202.banking.model.User;
import java.util.Optional;

public class LoginController{
    private UserDao userDao = new UserDao();
    private User loggedInUser;

    public boolean authenticate(String username,String password){
        Optional<User> result = userDao.findByUsername(username);

        if (result.isPresent() && result.get().verifyPassword(password)){
            loggedInUser = result.get();
            return true;
        }
        return false;
       }
       public User getLoggedInUser() {
        return loggedInUser;
       }
       public boolean isClerk(){
        return loggedInUser instanceof BankClerk;
       }
}

