public class BankAccountSimulation {
    public static void main(String[] args) {
        SavingsAccount acc = new SavingsAccount("ACC6577", "Pratik Dhumal", 1000.0);
        
        acc.showBalance();
        acc.deposit(500.0);
        acc.withdraw(200.0);
        acc.withdraw(1500.0);
        acc.showBalance();

        acc.printTransactionHistory();
    }
}
