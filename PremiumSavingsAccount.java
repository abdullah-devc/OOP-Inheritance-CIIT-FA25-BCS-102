public class PremiumSavingsAccount extends SavingsAccount {

    protected int rewardPoints;
    protected int freeTransactions;

    // Parameterized Constructor
    public PremiumSavingsAccount(String accountNumber, double balance,
                                 double interestRate, double minimumBalance,
                                 int rewardPoints, int freeTransactions) {
        super(accountNumber, balance, interestRate, minimumBalance); // chaining
        this.rewardPoints = rewardPoints;
        this.freeTransactions = freeTransactions;
    }

    // Override display()
    @Override
    public void display() {
        super.display(); // calling parent method
        System.out.println("Reward Points: " + rewardPoints);
        System.out.println("Free Transactions: " + freeTransactions);
    }

    // Override toString()
    @Override
    public String toString() {
        return super.toString() +
                ", PremiumSavingsAccount [Reward Points=" + rewardPoints +
                ", Free Transactions=" + freeTransactions + "]";
    }
}