class SavingsAccount extends Account {
    private String[] transactionHistory = new String[100];
    private int transactionCount = 0;

    public SavingsAccount(String accountNumber, String accountHolderName, double initialBalance) {
        super(accountNumber, accountHolderName, initialBalance);
    }

    @Override
    public void deposit(double amount) {
        super.deposit(amount);
        transactionHistory[transactionCount++] = "Deposited: " + amount;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            super.withdraw(amount);
            transactionHistory[transactionCount++] = "Withdrawn: " + amount;
        } else {
            System.out.println("Withdrawal failed: Insufficient balance.");
        }
    }

    public void printTransactionHistory() {
        System.out.println("\nTransaction History:");
        for (int i = 0; i < transactionCount; i++) {
            System.out.println(transactionHistory[i]);
        }
    }
}
