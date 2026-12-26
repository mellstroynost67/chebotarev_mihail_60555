public class CartItem {
    private final Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void addQuantity(int extraQuantity) {
        this.quantity += extraQuantity;
    }

    public double getTotalPrice() {
        return Math.round(product.getPrice() * quantity * 100.0) / 100.0;
    }
}

