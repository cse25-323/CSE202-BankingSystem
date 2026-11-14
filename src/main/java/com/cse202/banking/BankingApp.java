package com.cse202.banking;

import com.cse202.banking.dao.DatabaseConnection;
import com.cse202.banking.view.LoginView;
import javafx.application.Application;
import javafx.stage.Stage;

public class BankingApp extends Application{
    @Override 
    public void start (Stage stage){
        DatabaseConnection.setupDatabase();
        new LoginView(stage).show();
    }
public static void main(String[]args){
    launch(args);
  }
}