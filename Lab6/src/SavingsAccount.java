public class SavingsAccount extends BankAccount {
    private double rate = 0.025;  // 2.5% annual interest rate
    private int savingsNumber = 0;
    private String accountNumber;  // hides accountNumber from the superclass

    public SavingsAccount(String name, double initialAmount) {
        super(name, initialAmount);
        accountNumber = super.getAccountNumber() + "-" + savingsNumber;
    }

    public void postInterest() {
        double monthlyInterest = (getBalance() * rate) / 12;
        deposit(monthlyInterest);
    }

    @Override
    public String getAccountNumber() {
        return accountNumber;
    }

    public SavingsAccount(SavingsAccount originalAccount, double initialAmount) {
        super(originalAccount, initialAmount);
        this.savingsNumber = originalAccount.savingsNumber + 1;
        this.accountNumber = super.getAccountNumber() + "-" + this.savingsNumber;
    }
}
