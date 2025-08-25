import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        BankSystem bank = new BankSystem();

        while (true) {
            System.out.println("\n=== BANK SYSTEM MENU ===");
            System.out.println("1. Create customer");
            System.out.println("2. Create account");
            System.out.println("3. Make transaction");
            System.out.println("4. View all customers");
            System.out.println("5. View account statistics");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Try again.");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter first name: ");
                    String name = input.nextLine();

                    System.out.print("Enter surname: ");
                    String surname = input.nextLine();

                    System.out.print("Enter age: ");
                    int age;
                    try {
                        age = Integer.parseInt(input.nextLine());
                        if (age <= 0) throw new IllegalArgumentException();
                    } catch (Exception e) {
                        System.out.println("Invalid age.");
                        break;
                    }

                    Customer customer = bank.createCustomer(name, surname, age);
                    System.out.println("Customer created with ID: " + customer.getCustomerId());
                }

                case 2 -> {
                    System.out.print("Enter customer ID: ");
                    int customerId;
                    try {
                        customerId = Integer.parseInt(input.nextLine());
                    } catch (Exception e) {
                        System.out.println("Invalid customer ID.");
                        break;
                    }

                    Customer customer = bank.getCustomerById(customerId);
                    if (customer == null) {
                        System.out.println("Customer not found.");
                        break;
                    }

                    System.out.print("Enter initial balance: ");
                    double balance;
                    try {
                        balance = Double.parseDouble(input.nextLine());
                    } catch (Exception e) {
                        System.out.println("Invalid balance.");
                        break;
                    }

                    Account acc = bank.createAccount(customer, balance);
                    System.out.println("Account created with account number: " + acc.getAccountNr());
                }

                case 3 -> {
                    System.out.print("Enter sender's customer ID: ");
                    int senderId = Integer.parseInt(input.nextLine());
                    Customer sender = bank.getCustomerById(senderId);
                    if (sender == null) {
                        System.out.println("Sender not found.");
                        break;
                    }

                    System.out.print("Enter sender's account number: ");
                    int senderAccNr = Integer.parseInt(input.nextLine());
                    Account senderAcc = bank.getAccountByNr(senderAccNr);
                    if (senderAcc == null) {
                        System.out.println("Sender's account not found.");
                        break;
                    }

                    System.out.print("Enter recipient's customer ID: ");
                    int recipientId = Integer.parseInt(input.nextLine());
                    Customer recipient = bank.getCustomerById(recipientId);
                    if (recipient == null) {
                        System.out.println("Recipient not found.");
                        break;
                    }

                    System.out.print("Enter recipient's account number: ");
                    int recipientAccNr = Integer.parseInt(input.nextLine());
                    Account recipientAcc = bank.getAccountByNr(recipientAccNr);
                    if (recipientAcc == null) {
                        System.out.println("Recipient's account not found.");
                        break;
                    }

                    System.out.print("Enter amount to send: ");
                    double amount = Double.parseDouble(input.nextLine());

                    Transaction transaction = bank.makeTransaction(sender, senderAcc, recipient, recipientAcc, amount);
                    if (transaction != null) {
                        System.out.println("Transaction successful!");
                    } else {
                        System.out.println("Transaction failed.");
                    }
                }

                case 4 -> bank.printAllCustomers();

                case 5 -> {
                    System.out.print("Enter account number: ");
                    int accNr = Integer.parseInt(input.nextLine());
                    Account acc = bank.getAccountByNr(accNr);
                    if (acc == null) {
                        System.out.println("Account not found.");
                        break;
                    }

                    System.out.println("Account #" + accNr + " Statistics:");
                    System.out.println("  Total Sent Transactions: " + bank.getNumberOfSentTransactions(acc));
                    System.out.println("  Total Received Transactions: " + bank.getNumberOfReceivedTransactions(acc));
                    System.out.println("  Total Amount Sent: " + bank.getTotalAmountSent(acc));
                    System.out.println("  Total Amount Received: " + bank.getTotalAmountReceived(acc));
                }

                case 0 -> {
                    System.out.println("Exiting. Goodbye!");
                    input.close();
                    return;
                }

                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }
}
