import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Bank {
    private final String name;
    private final Map<String, Account> accounts;
    private final List<Transaction> history;
    private int nextAccountId;

    public Bank(String name) {
        this.name = name;
        this.accounts = new HashMap<>();
        this.history = new ArrayList<>();
        this.nextAccountId = 1001;
    }

    private String generateAccountNumber() {
        String number = "acc" + nextAccountId;
        nextAccountId++;
        return number;
    }

    public Account openAccount(String owner, double initialBalance) {
        String number = generateAccountNumber();
        Account account = new Account(owner, number, initialBalance);
        accounts.put(number, account);
        return account;
    }

    public DebitAccount openDebitAccount(String owner, double initialBalance, double minBalance) {
        String number = generateAccountNumber();
        DebitAccount account = new DebitAccount(owner, number, initialBalance, minBalance);
        accounts.put(number, account);
        return account;
    }

    public CreditAccount openCreditAccount(String owner, double initialBalance, double creditLimit) {
        String number = generateAccountNumber();
        CreditAccount account = new CreditAccount(owner, number, initialBalance, creditLimit);
        accounts.put(number, account);
        return account;
    }

    public Account findAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public boolean deposit(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            history.add(new Transaction("Пополнение", amount, null, accountNumber, false, "счёт не найден"));
            return false;
        }
        if (amount <= 0) {
            history.add(new Transaction("Пополнение", amount, null, accountNumber, false, "некорректная сумма"));
            return false;
        }
        account.deposit(amount);
        history.add(new Transaction("Пополнение", amount, null, accountNumber, true, ""));
        return true;
    }

    public boolean withdraw(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            history.add(new Transaction("Снятие", amount, accountNumber, null, false, "счёт не найден"));
            return false;
        }
        if (amount <= 0) {
            history.add(new Transaction("Снятие", amount, accountNumber, null, false, "некорректная сумма"));
            return false;
        }
        if (!account.withdraw(amount)) {
            history.add(new Transaction("Снятие", amount, accountNumber, null, false, "превышен доступный лимит/остаток"));
            return false;
        }
        history.add(new Transaction("Снятие", amount, accountNumber, null, true, ""));
        return true;
    }

    public boolean transfer(String fromNumber, String toNumber, double amount) {
        if (fromNumber != null && fromNumber.equals(toNumber)) {
            history.add(new Transaction("Перевод", amount, fromNumber, toNumber, false, "перевод самому себе запрещён"));
            return false;
        }
        Account from = accounts.get(fromNumber);
        Account to = accounts.get(toNumber);
        if (from == null || to == null) {
            history.add(new Transaction("Перевод", amount, fromNumber, toNumber, false, "один из счетов не найден"));
            return false;
        }
        if (amount <= 0) {
            history.add(new Transaction("Перевод", amount, fromNumber, toNumber, false, "некорректная сумма"));
            return false;
        }
        if (!from.withdraw(amount)) {
            history.add(new Transaction("Перевод", amount, fromNumber, toNumber, false, "недостаточно средств/лимита"));
            return false;
        }
        to.deposit(amount);
        history.add(new Transaction("Перевод", amount, fromNumber, toNumber, true, ""));
        return true;
    }

    public List<Transaction> getHistory() {
        return new ArrayList<>(history);
    }
}

