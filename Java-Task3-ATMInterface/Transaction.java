import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private String type;
    private double amount;
    private String details;
    private String dateTime;


    // Constructor
    public Transaction(String type, double amount, String details) {

        this.type = type;
        this.amount = amount;
        this.details = details;

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        this.dateTime = LocalDateTime.now().format(formatter);
    }


    // Display transaction details
    public String toString() {

        return dateTime +
                " | " +
                type +
                " | Amount: ₹" +
                amount +
                " | " +
                details;
    }

}