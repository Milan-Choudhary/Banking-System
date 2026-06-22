package main;

import model.*; 
import service.*;

/**
 * ============================================================
 *  Java OOP Banking System — All Four Pillars Demonstrated
 * ============================================================
 *  Pillars covered:
 *  1. Encapsulation  — private fields + getters/setters in Account/SavingsAccount/CurrentAccount
 *  2. Inheritance    — SavingsAccount & CurrentAccount extend Account
 *  3. Polymorphism   — method overriding (runtime) + overloading (compile-time)
 *  4. Abstraction    — abstract class Account + interface Transactable
 * ============================================================
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   Java OOP Banking System — All Pillars  ║");
        System.out.println("╚══════════════════════════════════════════╝\n");

        // ── 1. ENCAPSULATION ───────────────────────────────────────────
        System.out.println("▶ ENCAPSULATION — balance is private, accessed only via methods");
        SavingsAccount alice = new SavingsAccount("SAV-001", "Alice Sharma", 50000, 4.0);
        alice.deposit(10000);                   // controlled mutation
        System.out.println("Alice's balance after deposit: Rs. " + alice.getBalance());
        try {
            alice.deposit(-500);                // validation triggers
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // ── 2. INHERITANCE ─────────────────────────────────────────────
        System.out.println("\n▶ INHERITANCE — SavingsAccount & CurrentAccount extend Account");
        CurrentAccount bob = new CurrentAccount("CUR-001", "Bob Mehta", 30000, 10000);
        bob.withdraw(35000);                    // uses overdraft
        System.out.printf("Bob's balance after overdraft withdrawal: Rs. %.2f%n", bob.getBalance());

        // displayInfo() is inherited from Account — works for both subtypes
        alice.displayInfo();
        bob.displayInfo();

        // ── 3. POLYMORPHISM ────────────────────────────────────────────
        System.out.println("\n▶ POLYMORPHISM — Runtime (overriding) + Compile-time (overloading)");

        // Runtime: parent-type reference, child-type object
        Account acc1 = new SavingsAccount("SAV-002", "Carol Nair", 80000, 3.5);
        Account acc2 = new CurrentAccount("CUR-002", "Dave Patel", 20000, 5000);

        // Same method name, different behavior — decided at runtime by JVM
        System.out.printf("acc1 calculateInterest(): Rs. %.2f%n", acc1.calculateInterest());
        System.out.printf("acc2 calculateInterest(): Rs. %.2f%n", acc2.calculateInterest());

        // Compile-time: FeeCalculator.compute() is overloaded
        FeeCalculator calc = new FeeCalculator();
        calc.compute(alice);    // resolves to compute(SavingsAccount)
        calc.compute(bob);      // resolves to compute(CurrentAccount)
        calc.compute(acc1);     // resolves to compute(Account) — generic fallback

        // Runtime polymorphism across an Account[] array
        BankService bank = new BankService();
        bank.addAccount(alice);
        bank.addAccount(bob);
        bank.addAccount(acc1);
        bank.addAccount(acc2);
        calc.processAll(bank.getAllAccounts());

        // ── 4. ABSTRACTION ─────────────────────────────────────────────
        System.out.println("\n▶ ABSTRACTION — Transactable interface + abstract Account");

        // Interface reference — caller doesn't know if it's Savings or Current
        Transactable sender = new SavingsAccount("SAV-003", "Eve Roy", 100000, 4.5);
        Account receiver = new CurrentAccount("CUR-003", "Frank Das", 15000, 2000);

        // transferTo() is the interface contract — implementation hidden from caller
        ((SavingsAccount) sender).transferTo(receiver, 20000);

        System.out.printf("Receiver balance after transfer: Rs. %.2f%n", receiver.getBalance());

        // Abstract class — cannot instantiate Account directly (uncomment to see compile error)
        // Account a = new Account("X", "Y", 100);  // ERROR: Account is abstract

        System.out.println("\n✔ All four OOP pillars demonstrated successfully.");
    }
}
