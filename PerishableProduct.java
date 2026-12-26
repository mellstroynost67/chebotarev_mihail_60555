import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PerishableProduct extends Product {
    private final int discountDays = 3;
    private final double discountRate = 0.30;
    private final LocalDate expiryDate;

    public PerishableProduct(String name, double basePrice, int stock, LocalDate expiryDate) {
        super(name, basePrice, stock);
        this.expiryDate = expiryDate;
    }

    public boolean isExpired() {
        return LocalDate.now().isAfter(expiryDate);
    }

    @Override
    public boolean isAvailable(int quantity) {
        if (isExpired()) {
            return false;
        }
        return super.isAvailable(quantity);
    }

    @Override
    public double getActualPrice() {
        long daysLeft = ChronoUnit.DAYS.between(LocalDate.now(), expiryDate);
        if (daysLeft >= 0 && daysLeft <= discountDays) {
            return Math.round(getBasePrice() * (1 - discountRate) * 100.0) / 100.0;
        }
        return getBasePrice();
    }
}

