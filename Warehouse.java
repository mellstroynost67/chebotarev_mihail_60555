import java.util.HashMap;
import java.util.Map;

public class Warehouse {
    private final Map<Product, Integer> stock;

    public Warehouse() {
        this.stock = new HashMap<>();
    }

    public void addProduct(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Товар не может быть null");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Остаток не может быть отрицательным");
        }
        int current = stock.getOrDefault(product, 0);
        stock.put(product, current + quantity);
    }

    public boolean hasProduct(Product product) {
        return stock.containsKey(product);
    }

    public int getQuantity(Product product) {
        return stock.getOrDefault(product, 0);
    }

    public boolean isAvailable(Product product, int requestedQuantity) {
        return hasProduct(product) && requestedQuantity > 0 && getQuantity(product) >= requestedQuantity;
    }

    public void decreaseStock(Product product, int quantity) {
        if (!isAvailable(product, quantity)) {
            throw new IllegalArgumentException("Недостаточно товара на складе: " + product.getName());
        }
        stock.put(product, getQuantity(product) - quantity);
    }
}

