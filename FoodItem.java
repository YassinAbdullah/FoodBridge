import java.time.LocalDate;

public abstract class FoodItem implements Storable {
    private String name;
    private int quantity;
    private LocalDate expiryDate;

    public FoodItem(String name, int quantity, LocalDate expiryDate) {
        this.name = name;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public boolean isExpired() {
        return expiryDate.isBefore(LocalDate.now());
    }

    public void reduceQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be more than 0");
        }
        if (amount > quantity) {
            throw new IllegalArgumentException("Not enough " + name + " (only " + quantity + " left)");
        }
        quantity -= amount;
    }

    public abstract String getStorageAdvice();

    @Override
    public String toString() {
        return name + " x" + quantity +
                " | expires " + expiryDate +
                " | " + getStorageAdvice();
    }
}
