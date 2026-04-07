package week3workshop;

class BankAccount {
    private int accountNumber;
    private double balance;
    private String accountHolderName;
    private String accountHolderAddress;

    BankAccount() {
        System.out.println("User created!");
        this.accountNumber = 0;
        this.balance = 0;
        this.accountHolderName = "Unknown";
        this.accountHolderAddress = "Unknown";
    }

    BankAccount(int accountNumber) {
        this.accountNumber = accountNumber;
        this.balance = 0;
    }

    BankAccount(int accountNumber, double balance, String name, String address) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.accountHolderName = name;
        this.accountHolderAddress = address;
    }

    public void depositMoney(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
        System.out.println("Current Balance: " + balance);
    }

    public void withdrawMoney(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
        System.out.println("Current Balance: " + balance);
    }

    public double getBalance() {
        return balance;
    }

    public void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Name: " + accountHolderName);
        System.out.println("Address: " + accountHolderAddress);
        System.out.println("Balance: " + balance);
    }
}

public class Main {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount();
        acc1.displayDetails();

        BankAccount acc2 = new BankAccount(101, 5000, "Dilasha", "Biratnagar");
        acc2.displayDetails();

        acc2.depositMoney(2000);
        acc2.withdrawMoney(3000);

        System.out.println("Final Balance using getter: " + acc2.getBalance());
    }
}