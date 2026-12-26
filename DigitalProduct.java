public class DigitalProduct extends Product {
    public DigitalProduct(String name, double licensePrice) {
        super(name, licensePrice, 1);
    }

    @Override
    public boolean isAvailable(int quantity) {
        return quantity > 0;
    }

    @Override
    public void decreaseStock(int quantity) {
    }
}

