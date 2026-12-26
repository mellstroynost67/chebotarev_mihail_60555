import java.util.List;

public class Order {
    private final List<CartItem> items;
    private final double totalAmount;
    private final Account shopAccount;
    private boolean isPaid;

    public Order(Cart cart, Account shopAccount) {
        if (cart.getItems().isEmpty()) {
            throw new IllegalArgumentException("Нельзя оформить пустой заказ");
        }
        this.items = cart.getItems();
        this.totalAmount = cart.getTotal();
        this.shopAccount = shopAccount;
        this.isPaid = false;
    }

    public boolean pay(Account customerAccount, Bank bank) {
        if (isPaid) {
            throw new IllegalStateException("Заказ уже оплачен");
        }

        for (CartItem item : items) {
            if (!item.getProduct().isAvailable(item.getQuantity())) {
                System.out.println("Ошибка оформления: товар '" + item.getProduct().getName() + "' недоступен.");
                return false;
            }
        }

        boolean success = bank.transfer(customerAccount.getAccountNumber(), shopAccount.getAccountNumber(), totalAmount);
        if (!success) {
            System.out.println("Ошибка оплаты: банк отклонил платёж.");
            return false;
        }

        for (CartItem item : items) {
            item.getProduct().decreaseStock(item.getQuantity());
        }

        isPaid = true;
        System.out.println("Заказ успешно оплачен на сумму " + String.format("%.2f", totalAmount) + " руб.");
        return true;
    }

    public void printReceipt() {
        System.out.println("--- Чек заказа ---");
        for (CartItem item : items) {
            System.out.println(item.getProduct().getName() + ": " + item.getQuantity() + " шт. x "
                    + String.format("%.2f", item.getPriceAtMoment()) + " руб. = "
                    + String.format("%.2f", item.getTotalPrice()) + " руб.");
        }
        System.out.println("ИТОГО: " + String.format("%.2f", totalAmount) + " руб. | Статус: " + (isPaid ? "Оплачен" : "Не оплачен"));
    }
}

