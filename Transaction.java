import java.time.LocalDate;

public class Transaction {
    private LocalDate date;
    private String type;
    private double amount;
    private String description;

    public Transaction(String type, double amount, String description) {
        this.date = LocalDate.now();
        this.type = type;
        this.amount = amount;
        this.description = description;
    }

    @Override
    public String toString() {
        return date + " | " + type + " | " + amount + " | " + description;
    }
}

