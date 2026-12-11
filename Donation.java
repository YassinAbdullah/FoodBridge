import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Donation extends FoodRecord {

    private String donorId;
    private LocalDate date;

    public Donation(String donorId, String foodName, int quantity, LocalDate date) {
        super(foodName, quantity);
        if (donorId == null || donorId.trim().isEmpty()) {
            throw new IllegalArgumentException("Donor id cannot be empty");
        }
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be empty");
        }
        this.donorId = donorId.trim();
        this.date = date;
    }

    public Donation(String donorId, String foodName, int quantity) {
        this(donorId, foodName, quantity, LocalDate.now());
    }

    public String getDonorId() {
        return donorId;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return donorId + " donated " + getFoodName() + " x" + getQuantity() + " on " + date;
    }

    @Override
    public String toFileLine() {
        return donorId + "," + getFoodName() + "," + getQuantity() + "," + date;
    }

    public static Donation fromFileLine(String line) {
        if (line == null || line.trim().isEmpty()) {
            throw new IllegalArgumentException("Line cannot be empty");
        }
        String[] parts = line.split(",");
        if (parts.length != 4) {
            throw new IllegalArgumentException("Wrong donation line: " + line);
        }
        try {
            int quantity = Integer.parseInt(parts[2].trim());
            LocalDate date = LocalDate.parse(parts[3].trim());
            return new Donation(parts[0], parts[1], quantity, date);
        } catch (NumberFormatException | DateTimeParseException e) {
            throw new IllegalArgumentException("Wrong donation line: " + line);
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
