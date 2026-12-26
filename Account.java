public class Account {
    private final String owner;
    private final String accountNumber;
    private double balance;

    public Account(String owner, String accountNumber, double balance) {
        if (owner == null || owner.isBlank()) {
            throw new IllegalArgumentException("Владелец счёта не может быть пустым");
        }
        if (balance < 0) {
            throw new IllegalArgumentException("Начальный баланс не может быть отрицательным");
        }
        this.owner = owner;
        this.accountNumber = accountNumber;
        this.balance = balance;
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
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || !canWithdraw(amount)) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public String getInfo() {
        return "Расчётный счёт №" + accountNumber + " (" + owner + ") | Баланс: " + String.format("%.2f", balance) + " руб.";
    }
}

