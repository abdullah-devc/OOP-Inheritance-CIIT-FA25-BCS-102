public class SavingsAccount extends Account {

    protected double interestRate;
    protected double minimumBalance;

    // Parameterized Constructor
    public SavingsAccount(String accountNumber, double balance, double interestRate, double minimumBalance) {
        super(accountNumber, balance); // constructor chaining
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    public void addInterest() {
    	double interest = balance * (interestRate / 100);
    	balance += interest;
    	System.out.println("Interest Added: " + interest);
    }

    // Override display()
    @Override
    public void display() {
        super.display(); // calling parent method
        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Minimum Balance: " + minimumBalance);
    }

    // Override toString()
    @Override
    public String toString() {
        return super.toString() +
                ", SavingsAccount [Interest Rate=" + interestRate +
                ", Minimum Balance=" + minimumBalance + "]";
    }
}