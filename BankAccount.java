import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private String iban;
    protected double balance;
    private Client holder;
    private List<Transaction> transactions = new ArrayList<>();

    public BankAccount(String iban, Client holder) {
        this.iban = iban;
        this.holder = holder;
    }

    public String getIban() {
        return iban;
    }

    public Client getHolder() {
        return holder;
    }

    public double getBalance() {
        return balance;
    }

    public void addTransaction(String type, double amount, String desc) {
        Transaction t = new Transaction(type, amount, desc);
        transactions.add(t);
    }

    public void showTransactions() {
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }

    public void deposit(double amount) {
        balance += amount;
        addTransaction("DEPOSIT", amount, "Deposit");
    }

    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            addTransaction("WITHDRAWAL", amount, "Withdrawal");
        }
    }

    public void transfer(BankAccount target, double amount) {
        if (balance >= amount) {
            balance -= amount;
            target.balance += amount;

            addTransaction("TRANSFER OUT", amount, "To " + target.getIban());
            target.addTransaction("TRANSFER IN", amount, "From " + this.getIban());
        }
    }
}
