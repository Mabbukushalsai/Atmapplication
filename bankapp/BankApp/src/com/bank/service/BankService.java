package com.bank.service;

import java.util.List;

import com.bank.dao.AccountDAO;
import com.bank.dao.AccountDAOimpl;
import com.bank.dao.CustomerDAO;
import com.bank.dao.CustomerDAOImpl;
import com.bank.entity.BankAccount;
import com.bank.entity.Customer;
import com.bank.exception.BankException;

public class BankService {
    private AccountDAO accountDAO;
    private CustomerDAO customerDAO;

    public BankService() {
        this.accountDAO = new AccountDAOimpl();
        this.customerDAO = new CustomerDAOImpl();
    }

    // Return generated customer ID
    public int addCustomer(Customer customer) throws BankException {
        return customerDAO.addCustomer(customer);
    }

    // Return generated account ID
    public int addAccount(BankAccount account) throws BankException {
        return accountDAO.addAccount(account);
    }

    public void deposit(int accountId, double amount) throws BankException {
        accountDAO.deposit(accountId, amount);
    }

    public void withdraw(int accountId, double amount) throws BankException {
        accountDAO.withdraw(accountId, amount);
    }

    public double getBalance(int accountId) throws BankException {
        return accountDAO.getBalance(accountId);
    }

    public List<BankAccount> viewAllAccounts() {
        return accountDAO.getAllAccounts();
    }
}
