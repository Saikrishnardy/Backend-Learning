package Examples;
class BankAccount {
    String accountHolder;
    double balance;

    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    class Transaction {
        String transactionType;
        double amount;

        public Transaction(String transactionType, double amount) {
            this.transactionType = transactionType;
            this.amount = amount;
        }

        void displayTransaction() {
            System.out.println("Account Holder:" + accountHolder);
            System.out.println("Balance:" + balance);
            System.out.println("Transaction:" + transactionType);
            System.out.println("Amount:" + amount);

        }
    }
}

public class Bank {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount("sai", 2000);
        BankAccount a2 = new BankAccount("gk", 1000);
        BankAccount.Transaction t1 = a1.new Transaction("credit", 10000);
        t1.displayTransaction();
        BankAccount.Transaction t2 = a2.new Transaction("debit", 1000);
        t2.displayTransaction();
    }
}
