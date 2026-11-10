package com.cse202.banking.dao;

import com.cse202.banking.model.BankClerk;
import com.cse202.banking.model.CompanyCustomer;
import com.cse202.banking.model.Customer;
import com.cse202.banking.model.IndividualCustomer;
import com.cse202.banking.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class UserDao implements GenericDao<User, String> {

    @Override
    public void save(User user) {
        String sql = "INSERT INTO users (user_id, username, password, user_type, address, first_name, surname, "
                   + "id_number, employed, company_name, registration_number) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            fillUserValues(pstmt, user);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<User> findById(String userId) {
        return findOne("SELECT * FROM users WHERE user_id = ?", userId);
    }

    // extra query, not in GenericDao
    public Optional<User> findByUsername(String username) {
        return findOne("SELECT * FROM users WHERE username = ?", username);
    }

    @Override
    public List<User> findAll() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                users.add(mapRowToUser(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return users;
    }

    @Override
    public void update(User user) {
        String sql = "UPDATE users SET username = ?, password = ?, user_type = ?, address = ?, first_name = ?, "
                   + "surname = ?, id_number = ?, employed = ?, company_name = ?, registration_number = ? "
                   + "WHERE user_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, getUserType(user));
            setDetailValues(pstmt, user, 4);
            pstmt.setString(11, user.getUserId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteById(String userId) {
        String sql = "DELETE FROM users WHERE user_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, userId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Optional<User> findOne(String sql, String value) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, value);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRowToUser(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return Optional.empty();
    }

   
    private User mapRowToUser(ResultSet rs) throws SQLException {
        String type = rs.getString("user_type");
        if (type.equals("CLERK")) {
            return new BankClerk(rs.getString("user_id"), rs.getString("username"), rs.getString("password"));
        } else if (type.equals("COMPANY")) {
            return new CompanyCustomer(rs.getString("user_id"), rs.getString("username"), rs.getString("password"),
                    rs.getString("address"), rs.getString("company_name"), rs.getString("registration_number"));
        } else {
            return new IndividualCustomer(rs.getString("user_id"), rs.getString("username"), rs.getString("password"),
                    rs.getString("address"), rs.getString("first_name"), rs.getString("surname"),
                    rs.getString("id_number"), rs.getBoolean("employed"));
        }
    }

    private String getUserType(User user) {
        if (user instanceof BankClerk) {
            return "CLERK";
        } else if (user instanceof CompanyCustomer) {
            return "COMPANY";
        } else {
            return "INDIVIDUAL";
        }
    }

   
    private void fillUserValues(PreparedStatement pstmt, User user) throws SQLException {
        pstmt.setString(1, user.getUserId());
        pstmt.setString(2, user.getUsername());
        pstmt.setString(3, user.getPassword());
        pstmt.setString(4, getUserType(user));
        setDetailValues(pstmt, user, 5);
    }

    
    private void setDetailValues(PreparedStatement pstmt, User user, int start) throws SQLException {
        String address = null, firstName = null, surname = null, idNumber = null;
        Boolean employed = null;
        String companyName = null, registrationNumber = null;

        if (user instanceof Customer) {
            address = ((Customer) user).getAddress();
        }
        if (user instanceof IndividualCustomer) {
            IndividualCustomer person = (IndividualCustomer) user;
            firstName = person.getFirstName();
            surname = person.getSurname();
            idNumber = person.getIdNumber();
            employed = person.getEmployed();
        }
        if (user instanceof CompanyCustomer) {
            CompanyCustomer company = (CompanyCustomer) user;
            companyName = company.getCompanyName();
            registrationNumber = company.getRegistrationNumber();
        }
        pstmt.setString(start, address);
        pstmt.setString(start + 1, firstName);
        pstmt.setString(start + 2, surname);
        pstmt.setString(start + 3, idNumber);
        pstmt.setObject(start + 4, employed);
        pstmt.setString(start + 5, companyName);
        pstmt.setString(start + 6, registrationNumber);
    }
}