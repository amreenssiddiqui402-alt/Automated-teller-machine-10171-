import java.util.Scanner;

// Account Class
class Account {
    private double balance;

    public Account(double initialBalance) {
        this.balance = initialBalance;
    }

    public void withdraw(double amount) throws Exception {
        if (amount <= 0) {
            throw new Exception("Amount must be greater than 0");
        }
        if (amount > balance) {
            throw new Exception("Insufficient balance");
        }
        balance -= amount;
        System.out.println("Withdrawal successful!");
    }

    public double getBalance() {
        return balance;
    }
}

// ATM Service Class (naam change kiya)
class ATMService {
    static int PIN = 1234;

    public boolean authenticate(int enteredPin) {
        return enteredPin == PIN;
    }

    public void showMenu(Account account) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Withdraw");
            System.out.println("2. Check Balance");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        try {
                            System.out.print("Enter amount: ");
                            double amt = sc.nextDouble();
                            account.withdraw(amt);
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;

                    case 2:
                        System.out.println("Balance: " + account.getBalance());
                        break;

                    case 3:
                        System.out.println("Thank you for using ATM");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }

            } catch (Exception e) {
                System.out.println("Invalid input. Enter numbers only.");
                sc.next();
                choice = 0;
            }

        } while (choice != 3);
    }
}

// Main Class renamed to ATM
public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ATMService atm = new ATMService();
        Account account = new Account(5000);

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        if (atm.authenticate(pin)) {
            System.out.println("Login Successful!");
            atm.showMenu(account);
        } else {
            System.out.println("Invalid PIN!");
        }

        sc.close();
    }
}