import java.util.ArrayList;
import java.util.Iterator;


public class Inventory {


    private static final String EMPTY_MESSAGE = "Inventory is empty.";


    private ArrayList<FoodItem> items;

    public Inventory() {
        items = new ArrayList<>();
    }


    private static void validateName(String foodName) {
        if (foodName == null || foodName.trim().isEmpty())
            throw new IllegalArgumentException("Food name cannot be empty.");
    }


    public void addItem(FoodItem item) {
        if (item == null) throw new IllegalArgumentException("Food item cannot be null.");
        if (item.isExpired()) throw new IllegalArgumentException("Food is expired.");
        items.add(item);
    }


    public int getAvailable(String foodName) {
        validateName(foodName);
        int total = 0;
        for (FoodItem item : items)
            if (!item.isExpired() && item.getName().equalsIgnoreCase(foodName))
                total += item.getQuantity();
        return total;
    }


    public boolean take(String foodName, int amount) {
        validateName(foodName);
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive.");
        if (getAvailable(foodName) < amount) return false;

        int remaining = amount;
        Iterator<FoodItem> it = items.iterator();
        while (it.hasNext() && remaining > 0) {
            FoodItem item = it.next();
            if (!item.isExpired() && item.getName().equalsIgnoreCase(foodName)) {
                int taken = Math.min(item.getQuantity(), remaining);
                item.reduceQuantity(taken);
                remaining -= taken;
                if (item.getQuantity() == 0) it.remove();
            }
        }
        return true;
    }

    // Overloading: same name, different parameters - takes one unit
    public boolean take(String foodName) {
        return take(foodName, 1);
    }


    public int removeExpired() {
        int removed = 0;
        Iterator<FoodItem> it = items.iterator();
        while (it.hasNext()) {
            if (it.next().isExpired()) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }


    public void printAll() {
        if (items.isEmpty()) {
            System.out.println(EMPTY_MESSAGE);
            return;
        }
        for (FoodItem item : items) System.out.println(item);
    }


    public ArrayList<FoodItem> getItems() {
        return items;
    }


    @Override
    public String toString() {
        return "Inventory with " + items.size() + " item(s)";
    }
}
