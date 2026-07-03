public class SavingsAccount extends Account {
    private double rate;

    public SavingsAccount(String accountNo, double opening, double rate) {
        super(accountNo, opening);
        this.rate = rate;
    }

    @Override
    public boolean withdraw(double amount) {
        // Must refuse any request that takes balance below zero
        if (this.balance - amount >= 0) {
            this.balance -= amount;
            return true;
        }
        return false;
    }

    public void addInterest() {
        // Adds rate% of the balance to the balance
        this.balance += this.balance * (this.rate / 100.0);
    }
}