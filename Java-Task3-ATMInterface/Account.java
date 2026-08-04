public class Account {

    private String userId;
    private String pin;
    private String accountNumber;
    private double balance;


    // Constructor
    public Account(String userId, String pin, String accountNumber, double balance) {

        this.userId = userId;
        this.pin = pin;
        this.accountNumber = accountNumber;
        this.balance = balance;

    }


    // Check PIN
    public boolean checkPin(String enteredPin) {

        return pin.equals(enteredPin);

    }


    // Get User ID
    public String getUserId() {

        return userId;

    }


    // Get Account Number
    public String getAccountNumber() {

        return accountNumber;

    }


    // Get Balance
    public double getBalance() {

        return balance;

    }


    // Deposit Money
    public void deposit(double amount) {

        balance = balance + amount;

    }


    // Withdraw Money
    public boolean withdraw(double amount) {


        if(amount <= balance) {

            balance = balance - amount;
            return true;

        }

        return false;

    }

}