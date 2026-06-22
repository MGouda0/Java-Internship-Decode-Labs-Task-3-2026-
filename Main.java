import java.util.Scanner;

class BankAccount {
    private int accountNumber;
    private double balance;

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit Successful");
        } else {
            System.out.println("Invalid Amount");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

class ATM extends BankAccount {
    private double cashDispenser = 1000000;
    Scanner sc = new Scanner(System.in);

    public boolean authenticateUser() {
        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        if (pin == 5225) {
            System.out.println("PIN Valid");
            return true;
        }

        System.out.println("PIN Invalid");
        return false;
    }

    public void performTransaction() {
        System.out.println("\n1. Deposit");
        System.out.println("2. Withdraw");
        System.out.print("Choose Transaction: ");

        int choice = sc.nextInt();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        switch (choice) {
            case 1:
                deposit(amount);
                cashDispenser += amount;
                break;

            case 2:
                if (cashDispenser >= amount) {
                    withdraw(amount);
                    cashDispenser -= amount;
                } else {
                    System.out.println("ATM Out of Cash");
                }
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }

    public void start() {
        if (!authenticateUser()) {
            return;
        }

        int choice;

        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Transaction");
            System.out.println("2. Check Balance");
            System.out.println("3. Account Number");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    performTransaction();
                    break;

                case 2:
                    System.out.println("Balance = " + getBalance());
                    break;

                case 3:
                    System.out.println("Account Number = " + getAccountNumber());
                    break;

                case 4:
                    System.out.println("Thank You");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 4);
    }
}

public class Main {
    public static void main(String[] args) {

        ATM atm = new ATM();

        atm.setAccountNumber(1001);
        atm.setBalance(5000000);

        atm.start();
    }
}