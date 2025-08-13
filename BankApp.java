class BankAccount {
    String accountNumber;
    String accountHolderName;
    double balance;
    BankAccount(String accNum, String holder, double initialBalance) {
        accountNumber = accNum;
        accountHolderName = holder;
        balance = initialBalance;
    }
    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("₹" + amount + " deposited.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn.");
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    void displayDetails() {
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: ₹" + balance);
        System.out.println("-----------------------------");
    }
}

public class BankApp {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("A101", "Selva", 10000);
        BankAccount acc2 = new BankAccount("A102", "Kumar", 5000);

        acc1.deposit(2000);
        acc1.withdraw(4000);
        acc1.displayDetails();

        acc2.withdraw(6000);   
        acc2.deposit(1500);
        acc2.displayDetails();
    }
}
