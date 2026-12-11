import java.time.LocalDate;

public class PerishableFood extends FoodItem {
    private boolean needsFridge;

    public PerishableFood(String name, int quantity,
                          LocalDate expiryDate, boolean needsFridge) {
        super(name, quantity, expiryDate);
        this.needsFridge = needsFridge;
    }

    @Override
    public String getStorageAdvice() {
        return needsFridge ? "Keep in the fridge" : "Use soon";
    }

    @Override
    public String toFileLine() {
        return "PERISHABLE," + getName() + "," +
                getQuantity() + "," + getExpiryDate() +
                "," + needsFridge;
    }
}
