import java.util.ArrayList;
import java.util.Scanner;

public class ATM {

    private Bank bank;
    private Scanner scanner;
    private ArrayList<Transaction> history;


    // Constructor
    public ATM(Bank bank) {

        this.bank = bank;
        scanner = new Scanner(System.in);
        history = new ArrayList<>();

    }


    // Start ATM
    public void start() {

        System.out.println("===== Welcome to ATM =====");


        Account currentAccount = null;


        int attempts = 0;


        while(attempts < 3) {

            System.out.print("Enter User ID: ");
            String userId = scanner.nextLine();


            System.out.print("Enter PIN: ");
            String pin = scanner.nextLine();


            currentAccount = bank.login(userId, pin);


            if(currentAccount != null) {

                System.out.println("Login Successful!");
                break;

            }
            else {

                attempts++;
                System.out.println("Invalid User ID or PIN");

                System.out.println("Attempts left: " + (3-attempts));

            }

        }


        if(currentAccount == null) {

            System.out.println("Access Denied. Exiting...");
            return;

        }


        showMenu(currentAccount);

    }



    // Menu
    private void showMenu(Account account) {


        while(true) {


            System.out.println("\n===== ATM MENU =====");

            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");


            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();



            switch(choice) {


                case 1:
                    showHistory();
                    break;


                case 2:
                    withdraw(account);
                    break;


                case 3:
                    deposit(account);
                    break;


                case 4:
                    transfer(account);
                    break;


                case 5:

                    System.out.println("Thank you for using ATM");
                    return;


                default:

                    System.out.println("Invalid choice");

            }

        }

    }



    // Withdraw
    private void withdraw(Account account) {


        System.out.print("Enter withdrawal amount: ");

        double amount = scanner.nextDouble();


        if(account.withdraw(amount)) {


            history.add(
                new Transaction(
                    "Withdraw",
                    amount,
                    "Cash withdrawn"
                )
            );


            System.out.println("Withdrawal Successful");

        }
        else {

            System.out.println("Insufficient Funds");

        }

    }



    // Deposit
    private void deposit(Account account) {


        System.out.print("Enter deposit amount: ");

        double amount = scanner.nextDouble();


        account.deposit(amount);


        history.add(
            new Transaction(
                "Deposit",
                amount,
                "Money deposited"
            )
        );


        System.out.println("Deposit Successful");

    }



    // Transfer
    private void transfer(Account account) {


        System.out.print("Enter receiver account number: ");

        String receiver =
                scanner.next();


        Account receiverAccount =
                bank.findAccount(receiver);



        if(receiverAccount == null) {

            System.out.println("Account not found");
            return;

        }


        System.out.print("Enter amount: ");

        double amount =
                scanner.nextDouble();



        if(account.withdraw(amount)) {


            receiverAccount.deposit(amount);



            history.add(
                new Transaction(
                    "Transfer",
                    amount,
                    "Transferred to " + receiver
                )
            );


            System.out.println("Transfer Successful");


        }
        else {

            System.out.println("Insufficient Funds");

        }

    }



    // Transaction History
    private void showHistory() {


        System.out.println("\n===== Transaction History =====");


        if(history.isEmpty()) {

            System.out.println("No transactions yet");

        }
        else {


            for(Transaction transaction : history) {

                System.out.println(transaction);

            }

        }

    }

}