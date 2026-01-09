//Q1.
class Account {
    protected static int accCount = 1000;
    protected int accNo;
    protected String name;
    protected String accType;
    protected double balance;
    protected int day, month, year;

    Account(String name, String accType, double balance, int day, int month, int year) {
        this.accNo = ++accCount;
        this.name = name;
        this.accType = accType;
        this.balance = balance;
        this.day = day;
        this.month = month;
        this.year = year;

        System.out.println("\nAccount created successfully");
        System.out.println("Account No: " + accNo + " | Name: " + name + " | Type: " + accType);
    }
    void checkBalance() {
        System.out.println("Current Balance: Rs " + balance);
    }
    void deposit(double amount, int d, int m, int y) {
        balance += amount;
        day = d;
        month = m;
        year = y;
        System.out.println("Rs " + amount + " deposited on " + d + "/" + m + "/" + y);
    }
    void withdraw(double amount) {
        System.out.println("Withdrawal method of Account class");
    }
}
class StandardAccount extends Account {
    StandardAccount(String name, double balance, int day, int month, int year) {
        super(name, "Standard", balance, day, month, year);
    }
    @Override
    void withdraw(double amount) {
        if (amount <= balance) {
            if (amount <= 100000) {
                balance -= amount;
                System.out.println("Rs " + amount + " withdrawn without penalty.");
            } else if (amount <= 500000) {
                double penalty = amount * 0.0005;
                balance -= (amount + penalty);
                System.out.println("Rs " + amount + " withdrawn with penalty Rs " + penalty);
            } else {
                System.out.println("Withdrawal limit exceeded for Standard Account.");
                return;
            }
            checkBalance();
        } else {
            System.out.println("Insufficient balance.");
        }
    }
}
class PremiumAccount extends Account {
    PremiumAccount(String name, double balance, int day, int month, int year) {
        super(name, "Premium", balance, day, month, year);
    }
    @Override
    void withdraw(double amount) {
        if (amount <= balance && amount <= 1000000) {
            balance -= amount;
            System.out.println("Rs " + amount + " withdrawn successfully.");
            checkBalance();
        } else {
            System.out.println("Withdrawal failed. Limit exceeded or insufficient balance.");
        }
    }
}
public class bank {
    public static void main(String[] args) {
        Account acc;
        acc = new StandardAccount("Sanchi", 800000, 1, 1, 2025);
        acc.deposit(20000, 5, 1, 2025);
        acc.withdraw(120000);
        System.out.println("--------------------------------");
        acc = new PremiumAccount("Rahul", 1500000, 2, 1, 2025);
        acc.deposit(50000, 6, 1, 2025);
        acc.withdraw(700000);
    }
}


