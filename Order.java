import java.util.List;

public class Order {
    private final Cart cart;
    private final List<CartItem> items;
    private final double totalAmount;
    private final Warehouse warehouse;
    private final Account shopAccount;
    private boolean isPaid;

    public Order(Cart cart, Warehouse warehouse, Account shopAccount) {
        if (cart == null || cart.isEmpty()) {
            throw new IllegalArgumentException("Нельзя оформить пустой заказ");
        }
        if (cart.getTotalPrice() <= 0) {
            throw new IllegalArgumentException("Сумма заказа должна быть положительной");
        }
        this.cart = cart;
        this.items = cart.getItems();
        this.totalAmount = cart.getTotalPrice();
        this.warehouse = warehouse;
        this.shopAccount = shopAccount;
        this.isPaid = false;
    }

    public boolean pay(Account customerAccount, Bank bank) {
        if (isPaid) {
            throw new IllegalStateException("Заказ уже оплачен");
        }
        for (CartItem item : items) {
            if (!warehouse.isAvailable(item.getProduct(), item.getQuantity())) {
                System.out.println("Товар недоступен на складе: " + item.getProduct().getName());
                return false;
            }
        }
        boolean success = bank.transfer(customerAccount.getAccountNumber(), shopAccount.getAccountNumber(), totalAmount);
        if (!success) {
            System.out.println("Недостаточно средств для оплаты заказа");
            return false;
        }
        for (CartItem item : items) {
            warehouse.decreaseStock(item.getProduct(), item.getQuantity());
        }
        cart.clear();
        isPaid = true;
        System.out.println("Заказ оплачен на сумму " + totalAmount + " руб.");
        return true;
    }

    public void printReceipt() {
        System.out.println("--- Чек ---");
        for (CartItem item : items) {
            System.out.println(item.getProduct().getName() + ": " + item.getQuantity() + " шт. = " + item.getTotalPrice() + " руб.");
        }
        System.out.println("Итого: " + totalAmount + " руб. | Статус: " + (isPaid ? "Оплачен" : "Не оплачен"));
    }
}

