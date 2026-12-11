import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Scanner;

public class Main {

    private static Scanner in = new Scanner(System.in);
    private static ArrayList<User> users;
    private static Inventory inventory = new Inventory();
    private static ArrayList<Donation> donations;
    private static ArrayList<FoodRequest> requests;

    public static void main(String[] args) {
        users = FileManager.loadUsers();
        FileManager.loadFood(inventory);
        donations = FileManager.loadDonations();
        requests = FileManager.loadRequests();

        int choice = -1;
        while (choice != 0) {
            System.out.println("\n=== FoodBridge ===");
            System.out.println("1. Add donor\n2. Add family\n3. Donate food\n4. Request food");
            System.out.println("5. View inventory\n6. Give out food\n7. Remove expired food\n8. Show users\n0. Exit");

            try {
                choice = readNumber("Choose: ");
                switch (choice) {
                    case 1: addDonor(); break;
                    case 2: addFamily(); break;
                    case 3: donateFood(); break;
                    case 4: requestFood(); break;
                    case 5: inventory.printAll(); break;
                    case 6: giveOutFood(); break;
                    case 7: System.out.println("Removed " + inventory.removeExpired() + " expired items."); break;
                    case 8: for (User u : users) System.out.println(u); break;
                    case 0: System.out.println("Goodbye!"); break;
                    default: System.out.println("Choose a number from 0 to 8.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            } catch (DateTimeParseException e) {
                System.out.println("Wrong date. Example: 2026-12-31");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
            saveAll();
        }
    }

    private static void addDonor() {
        String name = readText("Name: ");
        String phone = readText("Phone: ");
        String type = readText("Donor type (Restaurant, Home...): ");
        String id = "U" + (users.size() + 1);
        users.add(new Donor(id, name, phone, type));
        System.out.println("Donor added. ID: " + id);
    }

    private static void addFamily() {
        String name = readText("Name: ");
        String phone = readText("Phone: ");
        int familySize = readNumber("Family size: ");
        int income = readNumber("Monthly income: ");
        String id = "U" + (users.size() + 1);
        users.add(new Beneficiary(id, name, phone, familySize, income));
        System.out.println("Family added. ID: " + id);
    }

    private static void donateFood() {
        User user = findUser(readText("Donor ID: "));
        if (!(user instanceof Donor)) {
            System.out.println("Donor not found.");
            return;
        }
        String foodName = readText("Food name: ");
        int quantity = readNumber("Quantity: ");
        LocalDate expiry = LocalDate.parse(readText("Expiry date (yyyy-mm-dd): "));

        FoodItem item;
        if (readText("Perishable? (y/n): ").equalsIgnoreCase("y")) {
            boolean fridge = readText("Needs a fridge? (y/n): ").equalsIgnoreCase("y");
            item = new PerishableFood(foodName, quantity, expiry, fridge);
        } else {
            item = new NonPerishableFood(foodName, quantity, expiry);
        }
        Donation donation = new Donation(user.getId(), foodName, quantity);
        inventory.addItem(item);
        donations.add(donation);
        System.out.println("Thank you! Food added.");
    }

    private static void requestFood() {
        User user = findUser(readText("Family ID: "));
        if (!(user instanceof Beneficiary)) {
            System.out.println("Family not found.");
            return;
        }
        Beneficiary family = (Beneficiary) user;
        String foodName = readText("Food name: ");
        int quantity = readNumber("Quantity: ");
        requests.add(new FoodRequest(family.getId(), foodName, quantity, family.getPriority()));
        System.out.println("Request saved. Priority: " + family.getPriority());
    }

    private static void giveOutFood() {
        Collections.sort(requests);
        Iterator<FoodRequest> it = requests.iterator();
        while (it.hasNext()) {
            FoodRequest r = it.next();
            if (inventory.take(r.getFoodName(), r.getQuantity())) {
                System.out.println("Served: " + r);
                it.remove();
            }
        }
        System.out.println(requests.size() + " requests still waiting.");
    }

    private static User findUser(String id) {
        for (User u : users) {
            if (u.getId().equalsIgnoreCase(id)) {
                return u;
            }
        }
        return null;
    }

    private static void saveAll() {
        FileManager.saveUsers(users);
        FileManager.saveFood(inventory);
        FileManager.saveDonations(donations);
        FileManager.saveRequests(requests);
    }


    private static String readText(String prompt) {
        System.out.print(prompt);
        String text = in.nextLine().trim();
        if (text.isEmpty() || text.contains(",")) {
            throw new IllegalArgumentException("Input can't be empty or contain commas.");
        }
        return text;
    }


    private static int readNumber(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(in.nextLine().trim());
    }
}