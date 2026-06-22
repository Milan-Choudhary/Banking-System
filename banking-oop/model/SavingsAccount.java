package model;

/**
 * INHERITANCE PILLAR — extends Account
 * POLYMORPHISM PILLAR — overrides withdraw() and calculateInterest()
 * ABSTRACTION PILLAR  — implements Transactable interface
 * ENCAPSULATION PILLAR — interestRate is private with controlled access
 */
public class SavingsAccount extends Account implements Transactable {

    // ENCAPSULATION — private field, not directly accessible outside
    private double interestRate;
    private static final double MINIMUM_BALANCE = 1000.0;

    public SavingsAccount(String accountNumber, String ownerName,
                          double initialBalance, double interestRate) {
        super(accountNumber, ownerName, initialBalance); // INHERITANCE — call parent constructor
        if (interestRate < 0) throw new IllegalArgumentException("Interest rate cannot be negative.");
        this.interestRate = interestRate;
    }

    // POLYMORPHISM — overrides abstract method in Account
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Withdrawal amount must be positive.");
        if (balance - amount < MINIMUM_BALANCE)
            throw new IllegalStateException(
                "Cannot withdraw. Minimum balance of Rs." + MINIMUM_BALANCE + " must be maintained.");
        balance -= amount;
    }

    // POLYMORPHISM — overrides abstract method; returns annual interest earned
    @Override
    public double calculateInterest() {
        return balance * interestRate / 100;
    }

    @Override
    public String getAccountType() { return "Savings Account"; }

    // ABSTRACTION — implements Transactable contract
    @Override
    public boolean transferTo(Account target, double amount) {
        try {
            withdraw(amount);
            target.deposit(amount);
            System.out.printf("Transferred Rs. %.2f from %s to %s%n",
                    amount, accountNumber, target.getAccountNumber());
            return true;
        } catch (Exception e) {
            System.out.println("Transfer failed: " + e.getMessage());
            return false;
        }
    }

    // ENCAPSULATION — getter only, no setter (rate is fixed at creation)
    public double getInterestRate() { return interestRate; }
}
