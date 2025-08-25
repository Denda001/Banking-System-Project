import java.util.ArrayList;

public class Account {
    private final int accountNr;
    private double currentBalance;
    //list of transactions since acc opened
    private final ArrayList<Transaction> transactions = new ArrayList<>();


    public int getAccountNr() {
        return accountNr;
    }

    public double getCurrentBalance() {
        return currentBalance;
    }

    public Account(int accountNr, double currentBalance){
        this.accountNr = accountNr;
        this.currentBalance = currentBalance;

    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public boolean isActive(){
        return currentBalance >= 0;
    }

    public boolean canSendMoney(){
        return isActive();
    }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit must be positive.");
        currentBalance += amount;
    }


    public boolean withdraw(double amount) {
        if (amount <= 0) return false;
        if (isActive() && currentBalance >= amount) {
            currentBalance -= amount;
            return true;
        }
        return false;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Account)) return false;
        Account other = (Account) o;
        return accountNr == other.accountNr;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(accountNr);
    }


}
