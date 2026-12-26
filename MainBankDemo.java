public class MainBankDemo {
    public static void main(String[] args) {
        Bank bank = new Bank("Учебный Банк");
        Account firstAccount = bank.openAccount("Иван", 1000);
        Account secondAccount = bank.openAccount("Мария", 500);

        bank.deposit(firstAccount.getAccountNumber(), 500);
        bank.withdraw(firstAccount.getAccountNumber(), 2000);
        bank.transfer(firstAccount.getAccountNumber(), secondAccount.getAccountNumber(), 700);
        bank.transfer(firstAccount.getAccountNumber(), firstAccount.getAccountNumber(), 100);

        System.out.println("Баланс Ивана: " + firstAccount.getBalance());
        System.out.println("Баланс Марии: " + secondAccount.getBalance());

        System.out.println("\nИстория операций:");
        for (Transaction transaction : bank.getHistory()) {
            System.out.println(transaction.getInfo());
        }
    }
}
