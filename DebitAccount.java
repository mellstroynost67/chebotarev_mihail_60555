public class DebitAccount extends Account {
    private final double minBalance;

    public DebitAccount(String owner, String accountNumber, double balance, double minBalance) {
        super(owner, accountNumber, balance);
        if (minBalance < 0) {
            throw new IllegalArgumentException("Неснижаемый остаток не может быть отрицательным");
        }
        if (balance < minBalance) {
            throw new IllegalArgumentException("Начальный баланс меньше неснижаемого остатка");
        }
        this.minBalance = minBalance;
    }

    @Override
    protected boolean canWithdraw(double amount) {
        return (getBalance() - amount) >= minBalance;
    }

    @Override
    public String getInfo() {
        return "Дебетовый счёт №" + getAccountNumber() + " (" + getOwner() + ") | Баланс: "
                + String.format("%.2f", getBalance()) + " руб. | Неснижаемый остаток: "
                + String.format("%.2f", minBalance) + " руб.";
    }
}
