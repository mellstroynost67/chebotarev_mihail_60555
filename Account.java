import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Account {
    private final String owner;
    private final String accountNumber;
    private double balance;
    private final List<String> history;

    public Account(String owner, String accountNumber, double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Начальный баланс не может быть отрицательным");
        }
        this.owner = owner;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.history = new ArrayList<>();
    }

    public String getOwner() {
        return owner;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    protected boolean canWithdraw(double amount) {
        return amount <= balance;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            log("Ошибка пополнения на " + amount + ": сумма должна быть > 0");
            return false;
        }
        balance += amount;
        log("Пополнение: +" + String.format("%.2f", amount) + " руб.");
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            log("Ошибка списания " + amount + ": сумма должна быть > 0");
            return false;
        }
        if (!canWithdraw(amount)) {
            log("ОТКАЗ в списании " + String.format("%.2f", amount) + " руб.");
            return false;
        }
        balance -= amount;
        log("Списание: -" + String.format("%.2f", amount) + " руб.");
        return true;
    }

    protected void log(String message) {
        String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        history.add("[" + time + "] " + message);
    }

    public List<String> getHistory() {
        return new ArrayList<>(history);
    }

    public String getInfo() {
        return "Расчётный счёт №" + accountNumber + " (" + owner + ") | Баланс: " + String.format("%.2f", balance) + " руб.";
    }
}

