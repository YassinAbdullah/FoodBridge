import java.io.File;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class FileManager {



    public static void saveUsers(ArrayList<User> users) {
        try {
            PrintWriter writer = new PrintWriter("users.txt");
            for (User u : users) {
                writer.println(u.toFileLine());
            }
            writer.close();
        } catch (Exception e) {
            System.out.println("Could not save users");
        }
    }

    public static void saveFood(Inventory inventory) {
        try {
            PrintWriter writer = new PrintWriter("food.txt");
            for (FoodItem item : inventory.getItems()) {
                writer.println(item.toFileLine());
            }
            writer.close();
        } catch (Exception e) {
            System.out.println("Could not save food");
        }
    }

    public static void saveDonations(ArrayList<Donation> donations) {
        try {
            PrintWriter writer = new PrintWriter("donations.txt");
            for (Donation d : donations) {
                writer.println(d.toFileLine());
            }
            writer.close();
        } catch (Exception e) {
            System.out.println("Could not save donations");
        }
    }

    public static void saveRequests(ArrayList<FoodRequest> requests) {
        try {
            PrintWriter writer = new PrintWriter("requests.txt");
            for (FoodRequest r : requests) {
                writer.println(r.toFileLine());
            }
            writer.close();
        } catch (Exception e) {
            System.out.println("Could not save requests");
        }
    }

    // ================= LOADING =================

    public static ArrayList<User> loadUsers() {
        ArrayList<User> users = new ArrayList<>();
        File file = new File("users.txt");
        if (!file.exists()) {
            return users;
        }
        try {
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String[] parts = reader.nextLine().split(",");
                if (parts[0].equals("DONOR")) {
                    users.add(new Donor(parts[1], parts[2], parts[3], parts[4]));
                } else if (parts[0].equals("FAMILY")) {
                    int familySize = Integer.parseInt(parts[4]);
                    double income = Double.parseDouble(parts[5]);
                    users.add(new Beneficiary(parts[1], parts[2], parts[3], familySize, income));
                }
            }
            reader.close();
        } catch (Exception e) {
            System.out.println("Error reading users.txt");
        }
        return users;
    }

    public static void loadFood(Inventory inventory) {
        File file = new File("food.txt");
        if (!file.exists()) {
            return;
        }
        try {
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String[] parts = reader.nextLine().split(",");
                String name = parts[1];
                int quantity = Integer.parseInt(parts[2]);
                LocalDate expiry = LocalDate.parse(parts[3]);
                if (parts[0].equals("PERISHABLE")) {
                    boolean needsFridge = Boolean.parseBoolean(parts[4]);
                    inventory.getItems().add(new PerishableFood(name, quantity, expiry, needsFridge));
                } else if (parts[0].equals("NONPERISHABLE")) {
                    inventory.getItems().add(new NonPerishableFood(name, quantity, expiry));
                }
            }
            reader.close();
        } catch (Exception e) {
            System.out.println("Error reading food.txt");
        }
    }

    public static ArrayList<Donation> loadDonations() {
        ArrayList<Donation> donations = new ArrayList<>();
        File file = new File("donations.txt");
        if (!file.exists()) {
            return donations;
        }
        try {
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String[] parts = reader.nextLine().split(",");
                int quantity = Integer.parseInt(parts[2]);
                LocalDate date = LocalDate.parse(parts[3]);
                donations.add(new Donation(parts[0], parts[1], quantity, date));
            }
            reader.close();
        } catch (Exception e) {
            System.out.println("Error reading donations.txt");
        }
        return donations;
    }

    public static ArrayList<FoodRequest> loadRequests() {
        ArrayList<FoodRequest> requests = new ArrayList<>();
        File file = new File("requests.txt");
        if (!file.exists()) {
            return requests;
        }
        try {
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String[] parts = reader.nextLine().split(",");
                int quantity = Integer.parseInt(parts[2]);
                int priority = Integer.parseInt(parts[3]);
                requests.add(new FoodRequest(parts[0], parts[1], quantity, priority));
            }
            reader.close();
        } catch (Exception e) {
            System.out.println("Error reading requests.txt");
        }
        return requests;
    }
}
