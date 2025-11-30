public class BankAccount {

    private String accountNumber;
    private String accountHolder;
    private double balance;

    private static String bankName = "ABC Bank";

    BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        if(initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            this.balance = 0;
            System.out.println("Invalid initial balance, set to 0");
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful! New balance: " + balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount + 2) {
            balance -= amount;
            chargeWithdrawalFee();
            System.out.println("Withdrawal successful! New balance: " + balance);
        } else {
            System.out.println("Invalid or insufficient balance for withdrawal.");
        }
    }

    private void chargeWithdrawalFee() {
        balance -= 2;
        System.out.println("$2 withdrawal fee applied");
    }

    public void transfer(BankAccount recipient, double amount) {
        
    }
}
