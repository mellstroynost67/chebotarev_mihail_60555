public class MainBankDemo {
    public static void main(String[] args) {
        Bank bank = new Bank("Учебный Банк");
        Account regularAccount = bank.openAccount("Иван", 1000);
        Account debitAccount = bank.openDebitAccount("Мария", 5000, 1000);
        Account creditAccount = bank.openCreditAccount("Пётр", 1000, 5000);

        System.out.println(regularAccount.getInfo());
        System.out.println(debitAccount.getInfo());
        System.out.println(creditAccount.getInfo());

        bank.deposit(regularAccount.getAccountNumber(), 500);
        bank.withdraw(debitAccount.getAccountNumber(), 4500);
        bank.withdraw(debitAccount.getAccountNumber(), 3500);
        bank.transfer(creditAccount.getAccountNumber(), regularAccount.getAccountNumber(), 5500);
        bank.transfer(regularAccount.getAccountNumber(), regularAccount.getAccountNumber(), 100);

        System.out.println("\nИтоговые балансы:");
        System.out.println(regularAccount.getInfo());
        System.out.println(debitAccount.getInfo());
        System.out.println(creditAccount.getInfo());

        System.out.println("\nИстория операций банка:");
        for (Transaction transaction : bank.getHistory()) {
            System.out.println(transaction.getInfo());
        }
    }
}
