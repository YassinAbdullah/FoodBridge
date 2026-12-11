import java.time.LocalDate;

public class NonPerishableFood extends FoodItem {
    public NonPerishableFood(String name, int quantity,
                             LocalDate expiryDate) {
        super(name, quantity, expiryDate);
    }

    @Override
    public String getStorageAdvice() {
        return "Store in a dry place";
    }

    @Override
    public String toFileLine() {
        return "NONPERISHABLE," + getName() + "," +
                getQuantity() + "," + getExpiryDate();
    }
}
