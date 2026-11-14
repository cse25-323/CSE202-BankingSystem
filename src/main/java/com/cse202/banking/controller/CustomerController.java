package com.cse202.banking.controller;

import com.cse202.banking.dao.UserDao;
import com.cse202.banking.model.CompanyCustomer;
import com.cse202.banking.model.Customer;
import com.cse202.banking.model.IndividualCustomer;


public class CustomerController {

    private UserDao userDao = new UserDao();

    public String registerCustomer(String type, String username, String password, String address,
                                   String firstName, String surname, String idNumber, boolean employed,
                                   String companyName, String registrationNumber) {
        if (type == null) {
            return "Please choose a customer type.";
        }
        if (isEmpty(username) || isEmpty(password) || isEmpty(address)) {
            return "Username, password and address are required.";
        }
        if (userDao.findByUsername(username).isPresent()) {
            return "That username is already taken.";
        }

        String userId = "U" + String.format("%03d", userDao.findAll().size() + 1);   // e.g. U009
        Customer customer;
        if (type.equals("Company")) {
            if (isEmpty(companyName) || isEmpty(registrationNumber)) {
                return "Company name and registration number are required.";
            }
            customer = new CompanyCustomer(userId, username, password, address, companyName, registrationNumber);
        } else {
            if (isEmpty(firstName) || isEmpty(surname) || isEmpty(idNumber)) {
                return "First name, surname and Omang/passport number are required.";
            }
            customer = new IndividualCustomer(userId, username, password, address,
                    firstName, surname, idNumber, employed);
        }
        userDao.save(customer);
        return customer.getDisplayName() + " registered with username " + username + ".";
    }

    private boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }
}