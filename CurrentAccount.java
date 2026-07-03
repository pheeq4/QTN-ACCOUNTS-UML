// CurrentAccount.java
public class CurrentAccount extends Account {
    // Private attribute (-)
    private double overdraft;

    public CurrentAccount(String accountNo, double opening, double overdraft) {
        super(accountNo, opening);
        this.overdraft = overdraft;
    }

    @Override
    public boolean withdraw(double amount) {
        // May take the balance negative, but only as far as the overdraft limit
        if (amount > 0 && (balance - amount >= -overdraft)) {
            balance -= amount;
            return true;
        }
        return false; // Request refused (overdraft limit exceeded)
    }
}