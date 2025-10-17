// CurrentAccount.java
public class CurrentAccount extends BankAccount {
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, String accountHolderName, double initialBalance, double overdraftLimit) {
        super(accountNumber, accountHolderName, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    // Allow withdrawals within overdraft limit
    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= (balance + overdraftLimit)) {
            balance -= amount;
            System.out.println("✅ Withdrawn: $" + amount);
        } else {
            System.out.println("❌ Withdrawal exceeds overdraft limit!");
        }
    }

    // Apply monthly service fee
    @Override
    public void applyInterestOrFee() {
        double fee = 10.0; // example fee
        balance -= fee;
        System.out.println("⚠️ Monthly service fee of $" + fee + " applied to your current account.");
    }
}
