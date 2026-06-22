package service;

import model.Account;
import model.SavingsAccount;
import model.CurrentAccount;
import model.Transactable;
import java.util.ArrayList;
import java.util.List;

/**
 * Service layer that ties all OOP pillars together.
 * Demonstrates how real applications compose these concepts.
 */
public class BankService {

    // ENCAPSULATION — internal list not exposed directly
    private List<Account> accounts = new ArrayList<>();

    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println("Account added: " + account.getAccountNumber()
                + " (" + account.getAccountType() + ")");
    }

    public Account findAccount(String accountNumber) {
        return accounts.stream()
                .filter(a -> a.getAccountNumber().equals(accountNumber))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Account not found: " + accountNumber));
    }

    // POLYMORPHISM via Transactable interface — works for any transferable account
    public boolean transfer(String fromAccNum, String toAccNum, double amount) {
        Account from = findAccount(fromAccNum);
        Account to   = findAccount(toAccNum);
        if (from instanceof Transactable transactable) {
            return transactable.transferTo(to, amount);
        }
        System.out.println("Source account does not support transfers.");
        return false;
    }

    public void printAllAccounts() {
        System.out.println("\n========== ALL ACCOUNTS ==========");
        accounts.forEach(Account::displayInfo);
    }

    // Returns as array for FeeCalculator.processAll() — runtime polymorphism demo
    public Account[] getAllAccounts() {
        return accounts.toArray(new Account[0]);
    }
}
