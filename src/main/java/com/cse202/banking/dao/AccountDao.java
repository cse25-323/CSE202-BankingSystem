package com.cse202.banking.dao;

import com.cse202.banking.model.Account;
import com.cse202.banking.model.AccountStatus;
import com.cse202.banking.model.ChequeAccount;
import com.cse202.banking.model.Customer;
import com.cse202.banking.model.InvestmentAccount;
import com.cse202.banking.model.SavingsAccount;
import com.cse202.banking.model.Transaction;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class AccountDao implements GenericDao<Account, String> {

    
    private UserDao userDao = new UserDao();
    private TransactionDao transactionDao = new TransactionDao();

    @Override
    public void save(Account account) {
        String sql = "INSERT INTO accounts (account_number, customer_id, account_type, balance, branch, status, "
                   + "company_name, company_address) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, account.getAccountNumber());
            pstmt.setString(2, account.getCustomer().getUserId());
            pstmt.setString(3, account.getAccountType());
            pstmt.setDouble(4, account.getBalance());
            pstmt.setString(5, account.getBranch());
            pstmt.setString(6, account.getStatus().toString());
            setEmployerValues(pstmt, account, 7);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<Account> findById(String accountNumber) {
        List<Account> found = findList("SELECT * FROM accounts WHERE account_number = ?", accountNumber);
        if (found.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(found.get(0));
    }

    @Override
    public List<Account> findAll() {
        return findList("SELECT * FROM accounts ORDER BY account_number", null);
    }

    public List<Account> findByCustomerId(String customerId) {
        return findList("SELECT * FROM accounts WHERE customer_id = ? ORDER BY account_number", customerId);
    }

    @Override
    public void update(Account account) {
        String sql = "UPDATE accounts SET balance = ?, branch = ?, status = ?, company_name = ?, "
                   + "company_address = ? WHERE account_number = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, account.getBalance());
            pstmt.setString(2, account.getBranch());
            pstmt.setString(3, account.getStatus().toString());
            setEmployerValues(pstmt, account, 4);
            pstmt.setString(6, account.getAccountNumber());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteById(String accountNumber) {
        String sql = "DELETE FROM accounts WHERE account_number = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, accountNumber);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

   
    private List<Account> findList(String sql, String value) {
        List<Account> accounts = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            if (value != null) {
                pstmt.setString(1, value);
            }
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    accounts.add(mapRowToAccount(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return accounts;
    }

    
    private Account mapRowToAccount(ResultSet rs) throws SQLException {
        String number = rs.getString("account_number");
        Customer customer = (Customer) userDao.findById(rs.getString("customer_id")).get();
        String type = rs.getString("account_type");

        Account account;
        if (type.equals("Savings")) {
            account = new SavingsAccount(number, customer);
        } else if (type.equals("Investment")) {
            account = new InvestmentAccount(number, customer);
        } else {
            account = new ChequeAccount(number, customer,
                    rs.getString("company_name"), rs.getString("company_address"));
        }
        account.setBalance(rs.getDouble("balance"));
        account.setBranch(rs.getString("branch"));
        account.setStatus(AccountStatus.valueOf(rs.getString("status")));

        for (Transaction t : transactionDao.findByAccountNumber(number)) {
            account.addTransaction(t);
        }
        return account;
    }

    
    private void setEmployerValues(PreparedStatement pstmt, Account account, int start) throws SQLException {
        if (account instanceof ChequeAccount) {
            ChequeAccount cheque = (ChequeAccount) account;
            pstmt.setString(start, cheque.getCompanyName());
            pstmt.setString(start + 1, cheque.getCompanyAddress());
        } else {
            pstmt.setString(start, null);
            pstmt.setString(start + 1, null);
        }
    }
}