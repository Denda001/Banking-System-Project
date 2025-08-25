import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String name;
    private String surname;
    private int age;
    private final int customerId;
    private final List<Account> accounts = new ArrayList<>();

    public int getCustomerId() {
        return customerId;
    }

    public int getAge() {
        return age;
    }

    public String getName(){
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public void setAge(int age) {
        if (age <= 0){
            throw new IllegalArgumentException("Age must be positive.");
        }
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public Customer(String name, String surname, int age, int customerId){
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.customerId = customerId;

    }

    public void addAccount(Account account){
        accounts.add(account);
    }

    public List<Account> getAccounts(){
        return accounts;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer)) return false;
        Customer other = (Customer) o;
        return customerId == other.customerId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(customerId);
    }

}
