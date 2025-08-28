package com.bank.dao;

import com.bank.entity.BankAccount;
import java.util.List;

public interface AccountDAO {
    int addAccount(BankAccount account);
    void deposit(int accountId, double amount);
    void withdraw(int accountId, double amount);
    double getBalance(int accountId);

    // Add this method
    List<BankAccount> getAllAccounts();
}
