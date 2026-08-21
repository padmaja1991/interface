public class CurrentAccount implements Interface {
    private double balance;

    public CurrentAccount(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited ₹" + amount + " to Current Account");
    }

    public void withdraw(double amount) {
        balance -= amount; // overdraft allowed
        System.out.println("Withdrawn ₹" + amount + " from Current Account (Overdraft allowed)");
    }

    public void checkBalance() {
        System.out.println("Current Account Balance: ₹" + balance);
    }
}
