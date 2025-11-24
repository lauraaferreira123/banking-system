public class SavingsAccount extends BankAccount {

    public SavingsAccount(String iban, Client holder) {
        super(iban, holder);
    }

    public double calculateInterest() {
        return getBalance() * 0.02; // 2%
    }
}

