// Customer.java
import java.util.ArrayList;
import java.util.List;

public class Customer {
    // Private attributes (-)
    private String name;
    private List<Account> accounts;

    public Customer(String name) {
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(Account a) {
        accounts.add(a);
    }

    // Returns the sum of the balances of all the customer's accounts
    public double totalWorth() {
        double total = 0.0;
        for (Account a : accounts) {
            total += a.getBalance();
        }
        return total;
    }
}