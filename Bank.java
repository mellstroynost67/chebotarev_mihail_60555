import java.util.HashMap;
import java.util.Map;

public class Bank {
    private final String name;
    private final Map<String, Account> accounts;

    public Bank(String name) {
        this.name = name;
        this.accounts = new HashMap<>();
    }

    public void addAccount(Account account) {
        accounts.put(account.getAccountNumber(), account);
    }

    public boolean transfer(String fromNumber, String toNumber, double amount) {
        Account from = accounts.get(fromNumber);
        Account to = accounts.get(toNumber);

        if (from == null || to == null) {
            System.out.println("Ошибка: один из счетов не найден");
            return false;
        }

        if (from.withdraw(amount)) {
            to.deposit(amount);
            return true;
        }
        return false;
    }
}

