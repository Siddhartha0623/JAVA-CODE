abstract class BankAccount {
    protected String accountHolder;
    protected double balance;

    // Constructor
    public BankAccount(String name, double bal) {
        accountHolder = name;
        balance = bal;
    }

    // Abstract method (must be implemented by child class)
    abstract void calculateInterest();

    // Normal methods
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public void showBalance() {
        System.out.println("Balance: " + balance);
    }
}

// Savings Account class
class SavingsAccount extends BankAccount {

    public SavingsAccount(String name, double bal) {
        super(name, bal);
    }

    @Override
    void calculateInterest() {
        double interest = balance * 0.04; // 4% interest
        System.out.println("Savings Interest: " + interest);
    }
}

// Current Account class
class CurrentAccount extends BankAccount {

    public CurrentAccount(String name, double bal) {
        super(name, bal);
    }

    @Override
    void calculateInterest() {
        System.out.println("No interest for Current Account");
    }
}

// Main Class
public class banking {
    public static void main(String[] args) {

        BankAccount acc1 = new SavingsAccount("Siddhartha", 1000);
        BankAccount acc2 = new CurrentAccount("Rahul", 2000);

        acc1.deposit(500);
        acc1.calculateInterest();
        acc1.showBalance();

        System.out.println();

        acc2.deposit(1000);
        acc2.calculateInterest();
        acc2.showBalance();
    }
}