// SavingsAccount.java
public class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String accountNumber, String accountHolderName, double initialBalance, double interestRate) {
        super(accountNumber, accountHolderName, initialBalance);
        this.interestRate = interestRate;
    }

    // Add interest to balance
    @Override
    public void applyInterestOrFee() {
        double interest = balance * interestRate / 100;
        balance += interest;
        System.out.println("💰 Interest of $" + interest + " added to your savings account.");
    }
}
