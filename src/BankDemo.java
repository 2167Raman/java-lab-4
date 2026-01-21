import java.util.Scanner;

class Account {
    static int nextAccNo = 1001;
    int accNo;
    String name;
    String accType;
    double balance;
    int day, month, year;

    Account(String name, String accType, double balance, int d, int m, int y) {
        this.accNo = nextAccNo++;
        this.name = name;
        this.accType = accType;
        this.balance = balance;
        this.day = d;
        this.month = m;
        this.year = y;
    }

    void checkBalance() {
        System.out.println("Current Balance: Rs " + balance);
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Rs " + amount + " deposited successfully.");
    }

    void withdraw(double amount) {
        System.out.println("Withdrawal rules not defined.");
    }
}

class StandardAccount extends Account {

    StandardAccount(String name, double balance, int d, int m, int y) {
        super(name, "Standard", balance, d, m, y);
    }

    @Override
    void withdraw(double amount) {
        if (amount <= 100000) {
            balance -= amount;
            System.out.println("Rs " + amount + " withdrawn (No charge).");
        }
        else if (amount <= 500000) {
            double penalty = amount * 0.0005;
            balance -= (amount + penalty);
            System.out.println("Rs " + amount + " withdrawn with penalty Rs " + penalty);
        }
        else {
            System.out.println("Withdrawal limit exceeded!");
        }
    }
}

class PremiumAccount extends Account {

    PremiumAccount(String name, double balance, int d, int m, int y) {
        super(name, "Premium", balance, d, m, y);
    }

    @Override
    void withdraw(double amount) {
        if (amount <= 1000000) {
            balance -= amount;
            System.out.println("Rs " + amount + " withdrawn successfully.");
        } else {
            System.out.println("Daily withdrawal limit exceeded!");
        }
    }
}

public class BankDemo {
    public static void main(String[] args) {
        
        Account a1 = new StandardAccount("Raman", 800000, 10, 1, 2026);
        Account a2 = new PremiumAccount("Amit", 2000000, 12, 1, 2026);

        System.out.println("\n--- Standard Account ---");
        a1.checkBalance();
        a1.withdraw(300000);
        a1.checkBalance();

        System.out.println("\n--- Premium Account ---");
        a2.checkBalance();
        a2.withdraw(900000);
        a2.checkBalance();
    }
}
