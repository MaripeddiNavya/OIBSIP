public class Main {

    public static void main(String[] args) {


        // Create Bank
        Bank bank = new Bank();



        // Create Accounts
        Account account1 =
                new Account(
                        "navya",
                        "1234",
                        "ACC101",
                        15000
                );


        Account account2 =
                new Account(
                        "ram",
                        "4321",
                        "ACC102",
                        10000
                );



        // Add accounts to bank
        bank.addAccount(account1);
        bank.addAccount(account2);



        // Start ATM
        ATM atm = new ATM(bank);

        atm.start();

    }

}