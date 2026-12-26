public class CreditAccount extends Account {
    private final double creditLimit;

    public CreditAccount(String owner, String accountNumber, double balance, double creditLimit) {
        super(owner, accountNumber, balance);
        if (creditLimit < 0) {
            throw new IllegalArgumentException("Кредитный лимит не может быть отрицательным");
        }
        this.creditLimit = creditLimit;
    }

    @Override
    protected boolean canWithdraw(double amount) {
        return (getBalance() - amount) >= -creditLimit;
    }

    @Override
    public String getInfo() {
        return "Кредитный счёт №" + getAccountNumber() + " (" + getOwner() + ") | Баланс: "
                + String.format("%.2f", getBalance()) + " руб. | Кредитный лимит: "
                + String.format("%.2f", creditLimit) + " руб.";
    }
}

