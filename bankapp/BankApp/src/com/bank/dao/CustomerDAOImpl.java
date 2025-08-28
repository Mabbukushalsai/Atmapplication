package com.bank.dao;

import com.bank.entity.Customer;
import com.bank.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CustomerDAOImpl implements CustomerDAO {

	@Override
	public int addCustomer(Customer customer) {
	    String sql = "INSERT INTO customer (name, email, password, created_at) VALUES (?, ?, ?, NOW())";

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

	        pstmt.setString(1, customer.getName());
	        pstmt.setString(2, customer.getEmail());
	        pstmt.setString(3, customer.getPassword());

	        int rows = pstmt.executeUpdate();
	        if (rows > 0) {
	            try (ResultSet rs = pstmt.getGeneratedKeys()) {
	                if (rs.next()) {
	                    int generatedId = rs.getInt(1);
	                    customer.setCustomerId(generatedId); // store in object
	                    System.out.println("✅ Customer registered successfully! Customer ID = " + generatedId);
	                    return generatedId; // ✅ return generated ID
	                }
	            }
	        }
	    } catch (SQLException e) {
	        System.err.println("❌ Error while adding customer: " + e.getMessage());
	    }
	    return -1; // failure
	}

}
