import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Cart {
    private final Map<Product, CartItem> items;
    private final Warehouse warehouse;

    public Cart(Warehouse warehouse) {
        this.warehouse = warehouse;
        this.items = new LinkedHashMap<>();
    }

    public void addItem(Product product, int quantity) {
        if (product == null || !warehouse.hasProduct(product)) {
            throw new IllegalArgumentException("Товар не найден на складе");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество должно быть положительным");
        }
        int alreadyInCart = items.containsKey(product) ? items.get(product).getQuantity() : 0;
        int totalRequested = alreadyInCart + quantity;

        if (!warehouse.isAvailable(product, totalRequested)) {
            throw new IllegalArgumentException("Недостаточно товара '" + product.getName() + "' на складе");
        }

        if (items.containsKey(product)) {
            items.get(product).addQuantity(quantity);
        } else {
            items.put(product, new CartItem(product, quantity));
        }
    }

    public List<CartItem> getItems() {
        return new ArrayList<>(items.values());
    }

    public double getTotalPrice() {
        double total = 0;
        for (CartItem item : items.values()) {
            total += item.getTotalPrice();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void clear() {
        items.clear();
    }
}

