// Main.java
public class Main {
    public static void main(String[] args) {
        // 1. Create a customer
        Customer customer = new Customer("John Doe");

        // 2. Create a Savings Account (Opening balance: $1000, Interest rate: 5% or 0.05)
        SavingsAccount savings = new SavingsAccount("SAV-101", 1000.0, 0.05);
        
        // 3. Create a Current Account (Opening balance: $500, Overdraft limit: $200)
        CurrentAccount current = new CurrentAccount("CUR-202", 500.0, 200.0);

        // 4. Aggregate accounts to the customer
        customer.addAccount(savings);
        customer.addAccount(current);

        // 5. Test Operations on Savings
        System.out.println("--- Savings Account Operations ---");
        System.out.println(savings.generateStatement());
        savings.addInterest(); // Add 5% interest ($50)
        System.out.println("After Interest: " + savings.generateStatement());
        
        boolean savingsWithdraw = savings.withdraw(1200); // Should fail (takes balance below 0)
        System.out.println("Withdraw $1200 successful? " + savingsWithdraw);

        // 6. Test Operations on Current Account
        System.out.println("\n--- Current Account Operations ---");
        System.out.println(current.generateStatement());
        
        boolean currentWithdraw1 = current.withdraw(600); // Goes to -$100 (Allowed, within $200 overdraft)
        System.out.println("Withdraw $600 (Overdraft) successful? " + currentWithdraw1);
        System.out.println(current.generateStatement());
        
        boolean currentWithdraw2 = current.withdraw(200); // Tries to go to -$300 (Should fail, limit is $200)
        System.out.println("Withdraw another $200 successful? " + currentWithdraw2);

        // 7. Test Total Worth
        System.out.println("\n--- Customer Financial Summary ---");
        System.out.println("Total Financial Worth of Customer: $" + customer.totalWorth());
    }
}