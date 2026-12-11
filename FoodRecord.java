import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;


public abstract class FoodRecord implements Storable {

    private String foodName;
    private int quantity;

    public FoodRecord(String foodName, int quantity) {
        if (foodName == null || foodName.trim().isEmpty()) {
            throw new IllegalArgumentException("Food name cannot be empty");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be more than 0");
        }
        this.foodName = foodName.trim();
        this.quantity = quantity;
    }

    public String getFoodName() {
        return foodName;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public abstract String toFileLine();

    public void saveToFile(String fileName) {
        saveToFile(fileName, true);
    }

    public void saveToFile(String fileName, boolean append) {
        if (fileName == null || fileName.trim().isEmpty()) {
            throw new IllegalArgumentException("File name cannot be empty");
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName.trim(), append))) {
            writer.write(toFileLine());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Could not save to " + fileName + ": " + e.getMessage());
        }
    }
}
