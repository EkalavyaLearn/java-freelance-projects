import java.util.*;

class Account {
    int accNo;
    double balance;

    Account(int accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }
}

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Account acc = new Account(1001, 5000);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Banking Application ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> deposit();
                case 2 -> withdraw();
                case 3 -> System.out.println("Balance: " + acc.balance);
                case 4 -> {
                    System.out.println("Thank you!");
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    static void deposit() {
        System.out.print("Amount: ");
        acc.balance += sc.nextDouble();
        System.out.println("Deposit successful");
    }

    static void withdraw() {
        System.out.print("Amount: ");
        double amt = sc.nextDouble();
        if (amt <= acc.balance) {
            acc.balance -= amt;
            System.out.println("Withdraw successful");
        } else {
            System.out.println("Insufficient balance");
        }
    }
}
