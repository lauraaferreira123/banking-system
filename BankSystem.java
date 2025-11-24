import java.util.ArrayList;
import java.util.List;

public class BankSystem {
    private List<BankAccount> accounts = new ArrayList<>();

    public void addAccount(BankAccount acc) {
        accounts.add(acc);
    }

    public BankAccount findByHolderId(String id) {
        for (BankAccount account : accounts) {
            if (account.getHolder().getIdNumber().equals(id)) {
                return account;
            }
        }
        return null;
    }
}

