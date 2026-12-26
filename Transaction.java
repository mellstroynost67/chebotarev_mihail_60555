import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private final String type;
    private final double amount;
    private final String fromAccount;
    private final String toAccount;
    private final boolean success;
    private final String reason;
    private final String time;

    public Transaction(String type, double amount, String fromAccount, String toAccount, boolean success, String reason) {
        this.type = type;
        this.amount = amount;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.success = success;
        this.reason = reason;
        this.time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getFromAccount() {
        return fromAccount;
    }

    public String getToAccount() {
        return toAccount;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getInfo() {
        String status = success ? "УСПЕХ" : "ОТКАЗ (" + reason + ")";
        String participants = "";
        if (fromAccount != null && toAccount != null) {
            participants = fromAccount + " -> " + toAccount;
        } else if (fromAccount != null) {
            participants = "счёт " + fromAccount;
        } else if (toAccount != null) {
            participants = "счёт " + toAccount;
        }
        return "[" + time + "] " + type + " | " + String.format("%.2f", amount) + " руб. | " + participants + " | " + status;
    }
}

