import java.util.ArrayList;

public class Bank {

    private ArrayList<Account> accounts;


    // Constructor
    public Bank() {

        accounts = new ArrayList<>();

    }


    // Add account
    public void addAccount(Account account) {

        accounts.add(account);

    }


    // Login verification
    public Account login(String userId, String pin) {

        for(Account account : accounts) {

            if(account.getUserId().equals(userId) 
                && account.checkPin(pin)) {

                return account;

            }

        }

        return null;

    }


    // Find account using account number
    public Account findAccount(String accountNumber) {

        for(Account account : accounts) {

            if(account.getAccountNumber().equals(accountNumber)) {

                return account;

            }

        }

        return null;

    }

}