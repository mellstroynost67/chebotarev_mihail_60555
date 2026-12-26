import java.time.LocalDate;

public class MainShopDemo {
    public static void main(String[] args) {
        Bank bank = new Bank("Мой Банк");
        Account shopAccount = new Account("Магазин", "shop01", 0);
        Account clientCredit = new CreditAccount("Алексей", "cliCrd", 500, 3000);
        Account clientDebit = new DebitAccount("Ольга", "cliDeb", 1200, 1000);

        bank.addAccount(shopAccount);
        bank.addAccount(clientCredit);
        bank.addAccount(clientDebit);

        Product book = new Product("Книга по Java", 1000, 5);
        Product milk = new PerishableProduct("Молоко", 100, 10, LocalDate.now().plusDays(2));
        Product yogurt = new PerishableProduct("Йогурт", 80, 5, LocalDate.now().minusDays(1));
        Product antivirus = new DigitalProduct("Антивирус", 1500);

        Cart cart = new Cart();
        cart.addItem(book, 1);
        cart.addItem(milk, 2);
        cart.addItem(antivirus, 1);

        try {
            cart.addItem(yogurt, 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Проверка просрочки: " + e.getMessage());
        }

        Order order = new Order(cart, shopAccount);
        order.printReceipt();

        System.out.println("\nПопытка оплаты с дебетового счёта (не хватит из-за неснижаемого остатка):");
        order.pay(clientDebit, bank);

        System.out.println("\nОплата с кредитного счёта:");
        order.pay(clientCredit, bank);
        order.printReceipt();

        System.out.println("\nОстаток книг на складе: " + book.getStock());
        System.out.println("Остаток антивируса: " + antivirus.getStock());
        System.out.println(clientCredit.getInfo());
        System.out.println(shopAccount.getInfo());
    }
}