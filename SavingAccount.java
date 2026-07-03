// SavingsAccount.java
public class SavingsAccount extends Account {
    // Private attribute (-)
    private double rate;

    public SavingsAccount(String accountNo, double opening, double rate) {
        super(accountNo, opening);
        this.rate = rate;
    }

    @Override
    public boolean withdraw(double amount) {
        // Refuse any request that would take the balance below zero
        if (amount > 0 && (balance - amount >= 0)) {
            balance -= amount;
            return true;
        }
        return false; // Request refused
    }

    public void addInterest() {
        // Adds rate% of the balance to the balance
        // Assumes rate is given as a fraction (e.g., 0.05 for 5%)
        balance += (balance * rate);
    }
}