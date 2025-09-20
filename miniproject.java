import java.util.HashMap;
import java.util.Scanner;

class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("₹" + amount + " deposited successfully!");
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn successfully!");
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    public void transfer(BankAccount toAccount, double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            toAccount.balance += amount;
            System.out.println("₹" + amount + " transferred successfully to " + toAccount.accountHolder);
        } else {
            System.out.println("Transfer failed! Insufficient balance or invalid amount.");
        }
    }

    public void checkBalance() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: ₹" + balance);
    }
}

public class OnlineBankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, BankAccount> accounts = new HashMap<>();

        while (true) {
            System.out.println("\n===== Online Banking System =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transfer Money");
            System.out.println("5. Check Balance");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Account Number: ");
                    String accNo = sc.nextLine();
                    System.out.print("Enter Account Holder Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Initial Balance: ");
                    double bal = sc.nextDouble();
                    sc.nextLine();
                    BankAccount newAcc = new BankAccount(accNo, name, bal);
                    accounts.put(accNo, newAcc);
                    System.out.println("Account created successfully!");
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextLine();
                    BankAccount acc1 = accounts.get(accNo);
                    if (acc1 != null) {
                        System.out.print("Enter Deposit Amount: ");
                        double dep = sc.nextDouble();
                        sc.nextLine();
                        acc1.deposit(dep);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextLine();
                    BankAccount acc2 = accounts.get(accNo);
                    if (acc2 != null) {
                        System.out.print("Enter Withdraw Amount: ");
                        double wit = sc.nextDouble();
                        sc.nextLine();
                        acc2.withdraw(wit);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Your Account Number: ");
                    String fromAcc = sc.nextLine();
                    System.out.print("Enter Recipient Account Number: ");
                    String toAcc = sc.nextLine();
                    BankAccount from = accounts.get(fromAcc);
                    BankAccount to = accounts.get(toAcc);
                    if (from != null && to != null) {
                        System.out.print("Enter Transfer Amount: ");
                        double amt = sc.nextDouble();
                        sc.nextLine();
                        from.transfer(to, amt);
                    } else {
                        System.out.println("One or both accounts not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextLine();
                    BankAccount acc3 = accounts.get(accNo);
                    if (acc3 != null) {
                        acc3.checkBalance();
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 6:
                    System.out.println("Thank you for using Online Banking System!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
