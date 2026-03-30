public class Demo {

    public static void main(String[] args) {

        // =========================
        // Base Class Object
        // =========================
        Account acc = new Account("ACC101", 1000);

        System.out.println("=== Account ===");

        System.out.println("\nBefore Deposit:");
        acc.display();

        acc.deposit(500);

        System.out.println("\nAfter Deposit:");
        acc.display();

        System.out.println("\nBefore Withdraw:");
        acc.display();

        acc.withdraw(200);

        System.out.println("\nAfter Withdraw:");
        acc.display();

        System.out.println("\nToString Output:");
        System.out.println(acc.toString());


        System.out.println("\n========================\n");


        // =========================
        // Savings Account Object
        // =========================
        SavingsAccount sa = new SavingsAccount("SA201", 2000, 5.5, 500);

        System.out.println("=== Savings Account ===");

        System.out.println("\nInitial State:");
        sa.display();

        sa.deposit(300);
        System.out.println("\nAfter Deposit:");
        sa.display();

        sa.withdraw(100);
        System.out.println("\nAfter Withdraw:");
        sa.display();

        // Interest demonstration
        System.out.println("\nApplying Interest...");
        sa.addInterest();

        System.out.println("\nAfter Interest:");
        sa.display();

        System.out.println("\nToString Output:");
        System.out.println(sa.toString());


        System.out.println("\n========================\n");


        // =========================
        // Premium Savings Account Object
        // =========================
        PremiumSavingsAccount psa = new PremiumSavingsAccount(
                "PSA301", 5000, 7.0, 1000, 200, 10
        );

        System.out.println("=== Premium Savings Account ===");

        System.out.println("\nInitial State:");
        psa.display();

        psa.deposit(1000);
        System.out.println("\nAfter Deposit:");
        psa.display();

        psa.withdraw(1500);
        System.out.println("\nAfter Withdraw:");
        psa.display();

        System.out.println("\nApplying Interest...");
        psa.addInterest(); // inherited method

        System.out.println("\nFinal State:");
        psa.display();

        System.out.println("\nToString Output:");
        System.out.println(psa.toString());
    }
}