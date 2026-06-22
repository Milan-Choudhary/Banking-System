package model;

/**
 * ABSTRACTION PILLAR
 * Abstract class defining the blueprint for all account types.
 * Cannot be instantiated directly — forces subclasses to implement core behavior.
 */
public abstract class Account {

    // ENCAPSULATION PILLAR — fields are protected (accessible to subclasses only)
    protected String accountNumber;
    protected String ownerName;
    protected double balance;

    // Constructor called via super() from child classes
    public Account(String accountNumber, String ownerName, double initialBalance) {
        if (initialBalance < 0) throw new IllegalArgumentException("Initial balance cannot be negative.");
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = initialBalance;
    }

    // Abstract methods — every subclass MUST implement these
    public abstract void withdraw(double amount);
    public abstract double calculateInterest();
    public abstract String getAccountType();

    // Concrete shared method — available to all subclasses
    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit amount must be positive.");
        balance += amount;
    }

    // ENCAPSULATION — controlled read access
    public double getBalance()        { return balance; }
    public String getAccountNumber()  { return accountNumber; }
    public String getOwnerName()      { return ownerName; }

    public void displayInfo() {
        System.out.println("------------------------------------------");
        System.out.println("Account Type   : " + getAccountType());
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Owner          : " + ownerName);
        System.out.printf ("Balance        : Rs. %.2f%n", balance);
        System.out.printf ("Interest/Fee   : Rs. %.2f%n", calculateInterest());
        System.out.println("------------------------------------------");
    }
}
