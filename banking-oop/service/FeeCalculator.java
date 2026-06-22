package service;

import model.Account;
import model.SavingsAccount;
import model.CurrentAccount;

/**
 * POLYMORPHISM PILLAR — Compile-time (static) polymorphism via method overloading.
 * Same method name compute(), resolved at compile time based on parameter type.
 *
 * Also demonstrates runtime polymorphism:
 * processAll(Account[]) works with any Account subtype — the JVM picks
 * the right calculateInterest() at runtime via dynamic dispatch.
 */
public class FeeCalculator {

    // Overloaded method 1 — for SavingsAccount
    public double compute(SavingsAccount account) {
        double interest = account.calculateInterest();
        System.out.printf("[Savings] Annual interest for %s: Rs. %.2f%n",
                account.getAccountNumber(), interest);
        return interest;
    }

    // Overloaded method 2 — for CurrentAccount
    public double compute(CurrentAccount account) {
        double fee = Math.abs(account.calculateInterest());
        System.out.printf("[Current] Monthly fee for %s: Rs. %.2f%n",
                account.getAccountNumber(), fee);
        return fee;
    }

    // Overloaded method 3 — generic fallback for any Account
    public double compute(Account account) {
        System.out.printf("[Generic] Charge for %s: Rs. %.2f%n",
                account.getAccountNumber(), account.calculateInterest());
        return account.calculateInterest();
    }

    /**
     * RUNTIME POLYMORPHISM — processes an array of Account references.
     * Each call to calculateInterest() dispatches to the actual subclass
     * implementation at runtime (dynamic dispatch / virtual method table).
     */
    public void processAll(Account[] accounts) {
        System.out.println("\n=== Processing all accounts (Runtime Polymorphism) ===");
        double total = 0;
        for (Account acc : accounts) {
            // JVM decides at runtime: SavingsAccount.calculateInterest()
            // or CurrentAccount.calculateInterest()
            double val = acc.calculateInterest();
            System.out.printf("%-20s | %-25s | Rs. %10.2f%n",
                    acc.getAccountType(), acc.getAccountNumber(), val);
            total += val;
        }
        System.out.printf("%-48s | Rs. %10.2f%n", "TOTAL", total);
    }
}
