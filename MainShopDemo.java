public class MainShopDemo {
    public static void main(String[] args) {
        Bank bank = new Bank("Мой Банк");
        Account shopAccount = bank.openAccount("Магазин", 0);
        Account buyerAccount = bank.openAccount("Алексей", 1500);

        Warehouse warehouse = new Warehouse();
        Product book = new Product("Книга", 800);
        Product pen = new Product("Ручка", 100);
        warehouse.addProduct(book, 3);
        warehouse.addProduct(pen, 10);

        Cart cart = new Cart(warehouse);
        cart.addItem(book, 1);
        cart.addItem(pen, 2);
        cart.addItem(pen, 3);

        Order order = new Order(cart, warehouse, shopAccount);
        order.printReceipt();

        order.pay(buyerAccount, bank);
        System.out.println("Корзина пуста? " + cart.isEmpty());
        System.out.println("Остаток книг: " + warehouse.getQuantity(book));
        System.out.println("Остаток ручек: " + warehouse.getQuantity(pen));

        System.out.println("\nИстория операций банка:");
        for (Transaction transaction : bank.getHistory()) {
            System.out.println(transaction.getInfo());
        }
    }
}
