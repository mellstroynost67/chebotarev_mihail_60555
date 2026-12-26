import java.util.ArrayList;
import java.util.List;

public class Cart {
    private final List<CartItem> items;

    public Cart() {
        this.items = new ArrayList<>();
    }

    public void addItem(Product product, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество должно быть больше нуля");
        }
        if (!product.isAvailable(quantity)) {
            throw new IllegalArgumentException("Товар недоступен: " + product.getName());
        }
        items.add(new CartItem(product, quantity, product.getActualPrice()));
    }

    public List<CartItem> getItems() {
        return new ArrayList<>(items);
    }

    public double getTotal() {
        double sum = 0;
        for (CartItem item : items) {
            sum += item.getTotalPrice();
        }
        return Math.round(sum * 100.0) / 100.0;
    }
}
