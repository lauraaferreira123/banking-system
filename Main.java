public class Main {
    public static void main(String[] args) {

        Client c1 = new Client("Ana", "111", "ana@email.com");
        Client c2 = new Client("Pedro", "222", "pedro@email.com");

        BankAccount acc1 = new SavingsAccount("PT01", c1);
        BankAccount acc2 = new PayrollAccount("PT02", c2, "TechCorp");

        acc1.deposit(500);
        acc1.withdraw(100);
        acc1.transfer(acc2, 200);

        System.out.println("Transactions for acc1:");
        acc1.showTransactions();

        System.out.println("\nTransactions for acc2:");
        acc2.showTransactions();

        System.out.println("\nInterest of acc1 (savings): " + ((SavingsAccount) acc1).calculateInterest());

        ((PayrollAccount) acc2).receivePayroll(1200);
        System.out.println("New balance after payroll: " + acc2.getBalance());
    }
}
