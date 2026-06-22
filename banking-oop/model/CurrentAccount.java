package model;

/**
 * INHERITANCE PILLAR — extends Account
 * POLYMORPHISM PILLAR — overrides withdraw() differently than SavingsAccount
 * ENCAPSULATION PILLAR — overdraftLimit is private
 */
public class CurrentAccount extends Account implements Transactable {

    private double overdraftLimit;
    private static final double MONTHLY_FEE = 250.0;

    public CurrentAccount(String accountNumber, String ownerName,
                          double initialBalance, double overdraftLimit) {
        super(accountNumber, ownerName, initialBalance);
        if (overdraftLimit < 0) throw new IllegalArgumentException("Overdraft limit cannot be negative.");
        this.overdraftLimit = overdraftLimit;
    }

    // POLYMORPHISM — same method name, completely different logic than SavingsAccount
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Withdrawal amount must be positive.");
        if (amount > balance + overdraftLimit)
            throw new IllegalStateException(
                "Exceeds overdraft limit. Max withdrawable: Rs." + (balance + overdraftLimit));
        balance -= amount;
    }

    // POLYMORPHISM — calculateInterest() returns monthly fee for current accounts
    @Override
    public double calculateInterest() {
        return -MONTHLY_FEE; // negative = a charge, not a gain
    }

    @Override
    public String getAccountType() { return "Current Account"; }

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

    public double getOverdraftLimit()  { return overdraftLimit; }
}
