import java.util.Date;

public class Transaction {
    private final Customer sending, receiving;
    private final Account sender, recipient;
    private final double amount;
    private final Date date;

    public Customer getSending() {
        return sending;
    }

    public Customer getReceiving() {
        return receiving;
    }

    public Account getRecipient() {
        return recipient;
    }

    public Account getSender() {
        return sender;
    }

    public Date getDate() {
        return new Date(date.getTime());
    }

    public double getAmount() {
        return amount;
    }

    public Transaction(Customer sending, Customer receiving, Account sender, Account recipient, double amount, Date date){
        if(amount <= 0){
            throw new IllegalArgumentException("Transaction amount must be positive.");
        }
        if(sender == null || recipient == null || sending == null || receiving == null || date == null){
            throw new IllegalArgumentException("Transaction fields cannot be null.");
        }

        this.sending = sending;
        this.receiving = receiving;
        this.sender = sender;
        this.recipient = recipient;
        this.amount = amount;
        this.date = new Date(date.getTime());

    }
}
