package com.cse202.banking.dao;

import com.cse202.banking.model.Transaction;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class TransactionDao implements GenericDao<Transaction, String> {

    @Override
    public void save(Transaction transaction) {
        String sql = "INSERT INTO transactions (transaction_id, account_number, type, amount, txn_date, "
                   + "balance_after, description) VALUES (?, ?, ?, ?, ?, ?, ?)";
        // the id is "accountNumber-n" (e.g. ACC1001-3), so the account number is the part before the "-"
        String id = transaction.getTransactionId();
        String accountNumber = id.substring(0, id.lastIndexOf("-"));
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, id);
            pstmt.setString(2, accountNumber);
            pstmt.setString(3, transaction.getType());
            pstmt.setDouble(4, transaction.getAmount());
            pstmt.setString(5, transaction.getDate());
            pstmt.setDouble(6, transaction.getBalanceAfter());
            pstmt.setString(7, transaction.getDescription());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<Transaction> findById(String transactionId) {
        String sql = "SELECT * FROM transactions WHERE transaction_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, transactionId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRowToTransaction(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return Optional.empty();
    }

    @Override
    public List<Transaction> findAll() {
        return findList("SELECT * FROM transactions ORDER BY transaction_id", null);
    }

    // extra query, not in GenericDao
    public List<Transaction> findByAccountNumber(String accountNumber) {
        return findList("SELECT * FROM transactions WHERE account_number = ? ORDER BY txn_date, transaction_id",
                accountNumber);
    }

    @Override
    public void update(Transaction transaction) {
        String sql = "UPDATE transactions SET type = ?, amount = ?, txn_date = ?, balance_after = ?, "
                   + "description = ? WHERE transaction_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, transaction.getType());
            pstmt.setDouble(2, transaction.getAmount());
            pstmt.setString(3, transaction.getDate());
            pstmt.setDouble(4, transaction.getBalanceAfter());
            pstmt.setString(5, transaction.getDescription());
            pstmt.setString(6, transaction.getTransactionId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteById(String transactionId) {
        String sql = "DELETE FROM transactions WHERE transaction_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, transactionId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    
    private List<Transaction> findList(String sql, String value) {
        List<Transaction> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            if (value != null) {
                pstmt.setString(1, value);
            }
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRowToTransaction(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    private Transaction mapRowToTransaction(ResultSet rs) throws SQLException {
        return new Transaction(rs.getString("transaction_id"), rs.getString("type"), rs.getDouble("amount"),
                rs.getString("txn_date"), rs.getDouble("balance_after"), rs.getString("description"));
    }
}