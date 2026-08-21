public class LoanAccount implements Interface {
    private double loanBalance;

    public LoanAccount(double loanBalance) {
        this.loanBalance = loanBalance;
    }

    public void deposit(double amount) {
        loanBalance -= amount;
        System.out.println("Paid ₹" + amount + " towards loan repayment");
    }

    public void withdraw(double amount) {
        System.out.println("Withdrawals not allowed from Loan Account");
    }

    public void checkBalance() {
        System.out.println("Remaining Loan Balance: ₹" + loanBalance);
    }
}
