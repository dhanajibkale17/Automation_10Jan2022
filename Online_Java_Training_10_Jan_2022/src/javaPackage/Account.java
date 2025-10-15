package javaPackage;

public class Account {
    private double balance;

    // Constructor to initialize the account with a starting balance
    public Account(double initialBalance) {
        if (initialBalance > 0.0) {
            balance = initialBalance;
        } else {
            balance = 0.0;
        }
    }

    // Method to deposit money into the account
    public void deposit(double amount) {
        if (amount > 0.0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    // Method to withdraw money from the account
    public void withdraw(double amount) {
        if (amount > 0.0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: $" + amount);
        } else if (amount > balance) {
            System.out.println("Insufficient funds.");
        } else {
            System.out.println("Withdrawal amount must be positive.");
        }
    }

    // Method to check the balance of the account
    public double getBalance() {
        return balance;
    }

    // Main method for testing the Account class
    public static void main(String[] args) {
        Account myAccount = new Account(100.0);
        System.out.println("Initial Balance: $" + myAccount.getBalance());

        myAccount.deposit(50.0);
        System.out.println("Current Balance: $" + myAccount.getBalance());

        myAccount.withdraw(30.0);
        System.out.println("Current Balance: $" + myAccount.getBalance());

        myAccount.withdraw(150.0); // Attempt to withdraw more than the balance
        System.out.println("Final Balance: $" + myAccount.getBalance());
    }
}
