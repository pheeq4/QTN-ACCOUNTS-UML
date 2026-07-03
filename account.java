// Account.java
public abstract class Account implements Statement {
    // Protected attributes (#)
    protected String accountNo;
    protected double balance;

    // Constructor mapping to UML parameters
    public Account(String accountNo, double opening) {
        this.accountNo = accountNo;
        this.balance = opening; 
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    // Abstract method returning boolean as specified in the diagram
    public abstract boolean withdraw(double amount);

    public double getBalance() {
        return balance;
    }

    // Sensible statement generation
    @Override
    public String generateStatement() {
        return "Account: " + accountNo + " | Balance: $" + String.format("%.2f", balance);
    }
}