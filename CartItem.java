public class CartItem {
    private final Product product;
    private final int quantity;
    private final double priceAtMoment;

    public CartItem(Product product, int quantity, double priceAtMoment) {
        this.product = product;
        this.quantity = quantity;
        this.priceAtMoment = priceAtMoment;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPriceAtMoment() {
        return priceAtMoment;
    }

    public double getTotalPrice() {
        return Math.round(priceAtMoment * quantity * 100.0) / 100.0;
    }
}