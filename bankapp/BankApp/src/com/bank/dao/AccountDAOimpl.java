package com.bank.dao;

import com.bank.entity.BankAccount;
import com.bank.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AccountDAOimpl implements AccountDAO {

	@Override
	public int addAccount(BankAccount account) {
	    String sql = "INSERT INTO account (customer_id, account_number, balance, created_at) VALUES (?, ?, ?, NOW())";

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

	        pstmt.setInt(1, account.getCustomerId());

	        // Generate unique account number if not set
	        if (account.getAccountNumber() == null || account.getAccountNumber().isEmpty()) {
	            account.setAccountNumber("ACC" + System.currentTimeMillis());
	        }
	        pstmt.setString(2, account.getAccountNumber());

	        pstmt.setDouble(3, account.getBalance());

	        int rows = pstmt.executeUpdate();
	        if (rows > 0) {
	            try (ResultSet rs = pstmt.getGeneratedKeys()) {
	                if (rs.next()) {
	                    int generatedAccountId = rs.getInt(1);
	                    account.setAccountId(generatedAccountId);
	                    System.out.println("✅ Account created successfully! Account ID = " + generatedAccountId);
	                    return generatedAccountId;
	                }
	            }
	        } else {
	            System.out.println("⚠️ Failed to create account.");
	        }
	    } catch (SQLException e) {
	        System.err.println("❌ Error while creating account: " + e.getMessage());
	    }
	    return -1; // failure
	}


    @Override
    public void deposit(int accountId, double amount) {
        String sql = "UPDATE account SET balance = balance + ? WHERE account_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDouble(1, amount);
            pstmt.setInt(2, accountId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void withdraw(int accountId, double amount) {
        String sql = "UPDATE account SET balance = balance - ? WHERE account_id = ? AND balance >= ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDouble(1, amount);
            pstmt.setInt(2, accountId);
            pstmt.setDouble(3, amount);
            int rows = pstmt.executeUpdate();
            if (rows == 0) {
                System.out.println("Insufficient funds or account not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public double getBalance(int accountId) {
        String sql = "SELECT balance FROM account WHERE account_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, accountId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getDouble("balance");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    // ✅ New method to view all accounts
    @Override
    public List<BankAccount> getAllAccounts() {
        List<BankAccount> accounts = new ArrayList<>();
        String sql = "SELECT * FROM account";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                BankAccount account = new BankAccount();
                account.setAccountId(rs.getInt("account_id"));
                account.setCustomerId(rs.getInt("customer_id"));
                account.setAccountNumber(rs.getString("account_number"));
                account.setBalance(rs.getDouble("balance"));
                // set other fields if present
                accounts.add(account);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return accounts;
    }

}
