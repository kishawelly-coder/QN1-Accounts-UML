public class Main {
    public static void main(String[] args) {
        // Create a customer
        Customer customer = new Customer("John Doe");

        // Create accounts
        SavingsAccount savings = new SavingsAccount("SAV-101", 1000.0, 5.0); // 5% interest rate
        CurrentAccount current = new CurrentAccount("CUR-202", 500.0, 200.0); // $200 overdraft limit

        // Add accounts to customer
        customer.addAccount(savings);
        customer.addAccount(current);

        System.out.println("--- Initial Account Setup ---");
        System.out.println(savings.generateStatement());
        System.out.println(current.generateStatement());

        // Perform Operations
        System.out.println("\n--- Performing Transactions ---");
        System.out.println("Withdrawing $500 from Savings: " + savings.withdraw(500.0));
        System.out.println("Withdrawing $600 from Savings (Should fail): " + savings.withdraw(600.0));

        System.out.println("Withdrawing $650 from Current (Uses $150 overdraft): " + current.withdraw(650.0));
        System.out.println("Withdrawing $100 more from Current (Should exceed overdraft): " + current.withdraw(100.0));

        // Add Interest to Savings
        savings.addInterest();
        System.out.println("\n--- After Adding 5% Interest to Savings ---");
        System.out.println(savings.generateStatement());

        // Final Calculations
        System.out.println("\n--- Summary ---");
        System.out.println("Customer: " + customer.getName());
        System.out.println("Total Worth: $" + customer.totalWorth());
    }
}