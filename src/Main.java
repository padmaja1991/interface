public class Main {
    public static void main(String[] args) {
        Interface savings = new SavingsAccount(5000.0);
        Interface current = new CurrentAccount(10000.0);
        Interface loan = new LoanAccount(200000.0);

        System.out.println("\n--- Savings Account Operations ---");
        savings.deposit(1000.0);
        savings.withdraw(2000.0);
        savings.checkBalance();

        System.out.println("\n--- Current Account Operations ---");
        current.deposit(5000.0);
        current.withdraw(12000.0);
        current.checkBalance();

        System.out.println("\n--- Loan Account Operations ---");
        loan.deposit(10000.0);
        loan.withdraw(5000.0);
        loan.checkBalance();
    }
}
