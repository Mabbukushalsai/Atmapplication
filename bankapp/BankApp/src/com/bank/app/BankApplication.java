package com.bank.app;

import com.bank.entity.BankAccount;
import com.bank.entity.Customer;
import com.bank.exception.BankException;
import com.bank.service.BankService;
import com.bank.dao.*;

import java.util.List;
import java.util.Scanner;

public class BankApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankService bankService = new BankService();

        while (true) {
            System.out.println("\n=== Bank Menu ===");
            System.out.println("1. Create Customer");
            System.out.println("2. Create Bank Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Check Balance");
            System.out.println("6. Exit");
            System.out.println("7. view");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            try {
                switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter password: ");
                    String password = sc.nextLine();

                    Customer customer = new Customer(name, email, password);
                    bankService.addCustomer(customer);

                    System.out.println("Customer created successfully! ID = " + customer.getCustomerId());
                    
                    break;

                case 2:
                    System.out.print("Enter customer ID: ");
                    int customerId = sc.nextInt();

                    System.out.print("Enter initial balance: ");
                    double balance = sc.nextDouble();

                    // Create BankAccount object (accountId will be auto-generated in DB)
                    BankAccount account = new BankAccount();
                    account.setCustomerId(customerId);
                    account.setBalance(balance);

                    // Add account to database and fetch generated ID
                    int newAccountId = bankService.addAccount(account);

                    if (newAccountId > 0) {
                        System.out.println("Bank account created successfully! Account ID: " + newAccountId);
                    } else {
                        System.out.println("⚠️ Failed to create bank account.");
                    }
                    break;

                    case 3:
                        System.out.print("Enter account ID: ");
                        int depAccId = sc.nextInt();

                        System.out.print("Enter amount to deposit: ");
                        double depAmount = sc.nextDouble();

                        bankService.deposit(depAccId, depAmount);
                        System.out.println("Deposit successful!");
                        break;

                    case 4:
                        System.out.print("Enter account ID: ");
                        int wAccId = sc.nextInt();

                        System.out.print("Enter amount to withdraw: ");
                        double wAmount = sc.nextDouble();

                        bankService.withdraw(wAccId, wAmount);
                        System.out.println("Withdrawal successful!");
                        break;

                    case 5:
                        System.out.print("Enter account ID: ");
                        int bAccId = sc.nextInt();

                        double accBalance = bankService.getBalance(bAccId);
                        System.out.println("Account Balance: " + accBalance);
                        break;

                    case 6:
                        System.out.println("Exiting... Thank you!");
                        sc.close();
                        System.exit(0);
                        break;
                    case 7: // Example: View All Accounts
                        List<BankAccount> accounts = bankService.viewAllAccounts();
                        if (accounts.isEmpty()) {
                            System.out.println("No accounts found.");
                        } else {
                            System.out.println("Account ID | Customer ID | Account Number | Balance");
                            for (BankAccount acc : accounts) {
                                System.out.printf("%d\t\t%d\t\t%s\t%.2f\n",
                                        acc.getAccountId(),
                                        acc.getCustomerId(),
                                        acc.getAccountNumber(),
                                        acc.getBalance());
                            }
                        }
                        break;


                    default:
                        System.out.println("Invalid option! Try again.");
                }
            } catch (BankException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
