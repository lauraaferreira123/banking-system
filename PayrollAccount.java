public class PayrollAccount extends BankAccount {
    private String company;

    public PayrollAccount(String iban, Client holder, String company) {
        super(iban, holder);
        this.company = company;
    }

    public void receivePayroll(double amount) {
        balance += amount;
        addTransaction("PAYROLL", amount, "Salary from " + company);
    }
}

