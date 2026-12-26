public class MainBankDemo {
    public static void main(String[] args) {
        Bank bank = new Bank("Учебный Банк");
        Account firstAccount = new Account("Иван", "acc01", 1000);
        Account debitAccount = new DebitAccount("Мария", "deb01", 5000, 1000);
        Account creditAccount = new CreditAccount("Пётр", "crd01", 1000, 5000);

        bank.addAccount(firstAccount);
        bank.addAccount(debitAccount);
        bank.addAccount(creditAccount);

        System.out.println(firstAccount.getInfo());
        System.out.println(debitAccount.getInfo());
        System.out.println(creditAccount.getInfo());

        System.out.println("\nПеревод с дебетового 4500: " + bank.transfer("deb01", "acc01", 4500));
        System.out.println("Перевод с дебетового 3500: " + bank.transfer("deb01", "acc01", 3500));
        System.out.println("Перевод с кредитного 5500: " + bank.transfer("crd01", "acc01", 5500));

        System.out.println("\nИтоговое состояние:");
        System.out.println(firstAccount.getInfo());
        System.out.println(debitAccount.getInfo());
        System.out.println(creditAccount.getInfo());

        System.out.println("\nИстория дебетового счёта:");
        for (String record : debitAccount.getHistory()) {
            System.out.println(record);
        }
    }
}
