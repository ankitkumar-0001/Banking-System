import java.util.ArrayList;
import java.util.Scanner;

// BankAccount Class
class BankAccount {

    private String name;
    private String accountNumber;
    private String address;
    private double balance;
    private int transactionCount;

    // Constructor
    public BankAccount(String name, String accountNumber, String address, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.address = address;
        this.balance = balance;
        this.transactionCount = 0;
    }

    // Getter for Account Number
    public String getAccountNumber() {
        return accountNumber;
    }

    // Deposit Method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionCount++;
            System.out.println("Deposit Successful!");
        } else {
            System.out.println("Invalid Deposit Amount!");
        }
    }

    // Withdraw Method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionCount++;
            System.out.println("Withdrawal Successful!");
        } else {
            System.out.println("Insufficient Balance or Invalid Amount!");
        }
    }

    // Change Address
    public void changeAddress(String newAddress) {
        address = newAddress;
        System.out.println("Address Updated Successfully!");
    }

    // Display Account Details
    public void displayAccount() {
        System.out.println("\n----------------------------");
        System.out.println("Account Holder Name : " + name);
        System.out.println("Account Number      : " + accountNumber);
        System.out.println("Address             : " + address);
        System.out.println("Current Balance     : " + balance);
        System.out.println("Total Transactions  : " + transactionCount);
        System.out.println("----------------------------");
    }

    // Show Transaction Count
    public void showTransactions() {
        System.out.println("Total Transactions: " + transactionCount);
    }
}

// Main Class
public class BankSystem {

    static ArrayList<BankAccount> accounts = new ArrayList<>();

    // Method to find account by account number
    public static BankAccount findAccount(String accNo) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(accNo)) {
                return acc;
            }
        }
        return null;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n====== BANK MANAGEMENT SYSTEM ======");
            System.out.println("1. Create New Account");
            System.out.println("2. Deposit Amount");
            System.out.println("3. Withdraw Amount");
            System.out.println("4. Change Address");
            System.out.println("5. Show Account Details");
            System.out.println("6. Show Total Transactions");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // Clear buffer

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Account Number: ");
                    String accNo = sc.nextLine();

                    System.out.print("Enter Address: ");
                    String address = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    BankAccount newAccount = new BankAccount(name, accNo, address, balance);
                    accounts.add(newAccount);

                    System.out.println("Account Created Successfully!");
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextLine();

                    BankAccount depositAcc = findAccount(accNo);

                    if (depositAcc != null) {
                        System.out.print("Enter Amount to Deposit: ");
                        double amount = sc.nextDouble();
                        depositAcc.deposit(amount);
                    } else {
                        System.out.println("Account Not Found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextLine();

                    BankAccount withdrawAcc = findAccount(accNo);

                    if (withdrawAcc != null) {
                        System.out.print("Enter Amount to Withdraw: ");
                        double amount = sc.nextDouble();
                        withdrawAcc.withdraw(amount);
                    } else {
                        System.out.println("Account Not Found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextLine();

                    BankAccount changeAcc = findAccount(accNo);

                    if (changeAcc != null) {
                        System.out.print("Enter New Address: ");
                        String newAddress = sc.nextLine();
                        changeAcc.changeAddress(newAddress);
                    } else {
                        System.out.println("Account Not Found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextLine();

                    BankAccount showAcc = findAccount(accNo);

                    if (showAcc != null) {
                        showAcc.displayAccount();
                    } else {
                        System.out.println("Account Not Found!");
                    }
                    break;

                case 6:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextLine();

                    BankAccount transAcc = findAccount(accNo);

                    if (transAcc != null) {
                        transAcc.showTransactions();
                    } else {
                        System.out.println("Account Not Found!");
                    }
                    break;

                case 7:
                    System.out.println("Thank You for Using Bank System!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}