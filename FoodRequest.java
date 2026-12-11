import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FoodRequest extends FoodRecord implements Comparable<FoodRequest> {

    private String beneficiaryId;
    private int priority;

    public FoodRequest(String beneficiaryId, String foodName, int quantity, int priority) {
        super(foodName, quantity);
        if (beneficiaryId == null || beneficiaryId.trim().isEmpty()) {
            throw new IllegalArgumentException("Family id cannot be empty");
        }
        if (priority < 1) {
            throw new IllegalArgumentException("Priority must be at least 1");
        }
        this.beneficiaryId = beneficiaryId.trim();
        this.priority = priority;
    }

    public String getBeneficiaryId() {
        return beneficiaryId;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public int compareTo(FoodRequest other) {
        return other.getPriority() - this.priority;
    }

    @Override
    public String toString() {
        return beneficiaryId + " asks for " + getFoodName() + " x" + getQuantity()
                + " | priority " + priority;
    }

    @Override
    public String toFileLine() {
        return beneficiaryId + "," + getFoodName() + "," + getQuantity() + "," + priority;
    }

    public static FoodRequest fromFileLine(String line) {
        if (line == null || line.trim().isEmpty()) {
            throw new IllegalArgumentException("Line cannot be empty");
        }
        String[] parts = line.split(",");
        if (parts.length != 4) {
            throw new IllegalArgumentException("Wrong request line: " + line);
        }
        try {
            int quantity = Integer.parseInt(parts[2].trim());
            int priority = Integer.parseInt(parts[3].trim());
            return new FoodRequest(parts[0], parts[1], quantity, priority);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Wrong request line: " + line);
        }
    }

    public static void printFile(String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    System.out.println(fromFileLine(line));
                } catch (IllegalArgumentException e) {
                    System.out.println("Skipped: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read " + fileName + ": " + e.getMessage());
        }
    }
}
