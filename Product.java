public class Product {
    private final String name;
    private final double basePrice;
    private int stock;

    public Product(String name, double basePrice, int stock) {
        if (basePrice < 0 || stock < 0) {
            throw new IllegalArgumentException("Цена и количество не могут быть отрицательными");
        }
        this.name = name;
        this.basePrice = basePrice;
        this.stock = stock;
    }

    public String getName() {
        return name;
    }

    protected double getBasePrice() {
        return basePrice;
    }

    public int getStock() {
        return stock;
    }

    public double getActualPrice() {
        return basePrice;
    }

    public boolean isAvailable(int quantity) {
        return quantity > 0 && stock >= quantity;
    }

    public void decreaseStock(int quantity) {
        if (!isAvailable(quantity)) {
            throw new IllegalArgumentException("Недостаточно товара на складе: " + name);
        }
        stock -= quantity;
    }
}
