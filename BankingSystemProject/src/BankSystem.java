import java.util.*;

public class BankSystem {
    private List<Customer> customers = new ArrayList<>();
    private Map<Integer, Account> accountsByNr = new HashMap<>();
    private List<Transaction> allTransactions = new ArrayList<>();

    private int nextCustomerId = 1;
    private int nextAccountNr = 1001;

    public Customer createCustomer(String name, String surname, int age) {
        for (Customer existing : customers) {
            if (existing.getName().equalsIgnoreCase(name)
                    && existing.getSurname().equalsIgnoreCase(surname)
                    && existing.getAge() == age) {
                System.out.println("Customer already exists. Returning existing customer.");
                return existing;
            }
        }

        int id = nextCustomerId++;
        Customer customer = new Customer(name, surname, age, id);
        customers.add(customer);
        return customer;
    }

    public Account createAccount(Customer customer, double balance){
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null.");
        }
        int accountNr = nextAccountNr++;
        Account account = new Account(accountNr, balance);
        accountsByNr.put(accountNr, account);
        customer.addAccount(account);
        return account;
    }

    public Transaction makeTransaction(Customer sender, Account senderAcc, Customer recipient, Account recipientAcc, double amount) {
        if (!senderAcc.withdraw(amount)) {
            System.out.println("Transaction failed: Account inactive or insufficient balance.");
            return null;
        }

        // Proceed with the transaction
        Date date = new Date();
        Transaction transaction = new Transaction(sender, recipient, senderAcc, recipientAcc, amount, date);

        recipientAcc.deposit(amount);

        senderAcc.addTransaction(transaction);
        recipientAcc.addTransaction(transaction);
        allTransactions.add(transaction); // optional but good to have

        return transaction;
    }

    public int getNumberOfReceivedTransactions(Account acc){
        int n = 0;
        for(Transaction t : acc.getTransactions()){
            if(t.getRecipient().equals(acc)){
                n++;
            }
        }
        return n;
    }

    public int getNumberOfSentTransactions(Account acc){
        int n = 0;
        for(Transaction t : acc.getTransactions()){
            if(t.getSender().equals(acc)){
                n++;
            }
        }
        return n;
    }

    public double getTotalAmountReceived(Account acc){
        double n = 0;
        for(Transaction t : acc.getTransactions()){
            if(t.getRecipient().equals(acc)){
                n += t.getAmount();
            }
        }
        return n;
    }

    public double getTotalAmountSent(Account acc){
        double n = 0;
        for(Transaction t : acc.getTransactions()){
            if(t.getSender().equals(acc)){
                n += t.getAmount();
            }
        }
        return n;
    }

    public void printAllCustomers() {
        for (Customer c : customers) {
            System.out.println("Customer ID: " + c.getCustomerId() +
                    ", Name: " + c.getName() + " " + c.getSurname() +
                    ", Age: " + c.getAge());

            for (Account a : c.getAccounts()) {
                System.out.println("  Account #" + a.getAccountNr() +
                        ", Balance: " + a.getCurrentBalance() +
                        ", Active: " + a.isActive());
            }
            System.out.println();
        }
    }

    public Customer getCustomerById(int id) {
        for (Customer c : customers) {
            if (c.getCustomerId() == id) {
                return c;
            }
        }
        return null;
    }


    public Account getAccountByNr(int nr) {
        return accountsByNr.get(nr);
    }

}
