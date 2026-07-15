package project2;

import java.util.*;

class Item {
    int id;
    String name;
    int qty;

    Item(int id, String name, int qty) {
        this.id = id;
        this.name = name;
        this.qty = qty;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Qty: " + qty;
    }
}

public class Main {

    static Scanner scanner = new Scanner(System.in);

    // 1. DATA STRUCTURE 1: Linked List
    static LinkedList<Item> inventoryList = new LinkedList<>();

    // 2. DATA STRUCTURE 2: Stack
    static Stack<String> transactionHistory = new Stack<>();

    private static int getSafeIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("✗ Invalid input! Please enter a valid number.\n");
                scanner.nextLine(); // clear the invalid input from scanner buffer
            }
        }
    }

    private static Item findItemById(int id) {
        for (Item item : inventoryList) {
            if (item.id == id) {
                return item;
            }
        }
        return null;
    }

    public static void addItem() {
        int id = getSafeIntInput("Enter Item Id: ");

        System.out.print("Enter Item Name: ");
        String name = scanner.nextLine();

        int qty = getSafeIntInput("Enter Quantity: ");

        // Check item ID
        if (findItemById(id) != null) {
            System.out.println("✗ Item Id already exists!\n");
        } else {
            Item newItem = new Item(id, name, qty);

            // Adding the item to the Linked List
            inventoryList.add(newItem);

            // Pushing the operation log into the Stack
            transactionHistory.push("Added Item: " + name + " (Qty: " + qty + ")");

            System.out.println(" ✔ Item Added Successfully!\n");
        }
    }

    public static void viewInventory() {
        if (inventoryList.isEmpty()) {
            System.out.println("⟁ No items in inventory.\n");
        } else {
            System.out.println("\n--- Current Inventory ---");

            // 3. DATA STRUCTURE 3: ArrayList / Array
            List<Item> displayList = new ArrayList<>(inventoryList);

            for (Item item : displayList) {
                System.out.println(item);
            }
            System.out.println("-------------------------\n");
        }
    }

    public static void updateQuantity() {
        int id = getSafeIntInput("Enter Item Id to update: ");

        Item item = findItemById(id);
        if (item != null) {
            int qty = getSafeIntInput("Enter new Quantity: ");

            int oldQty = item.qty;
            item.qty = qty; // Updating the value inside the Linked List

            // Pushing the update operation into the Stack
            transactionHistory.push("Updated Item ID " + id + ": Qty changed from " + oldQty + " to " + qty);
            System.out.println("✔ Quantity Updated!\n");
        } else {
            System.out.println("✗ Item not found!\n");
        }
    }

    public static void removeItem() {
        int id = getSafeIntInput("Enter Item Id to remove: ");

        Item item = findItemById(id);
        if (item != null) {
            // Removing the item from the Linked List
            inventoryList.remove(item);

            // Pushing the removal operation into the Stack
            transactionHistory.push("Removed Item: " + item.name);
            System.out.println("✔ Item removed successfully!\n");
        } else {
            System.out.println("✗ Item not found!\n");
        }
    }

    // Displays the activity history
    public static void viewRecentTransactions() {
        if (transactionHistory.isEmpty()) {
            System.out.println("⟁ No recent transactions.\n");
        } else {
            System.out.println("\n--- Recent Activity Log (LIFO - Stack) ---");
            // Iterating backwards to show the most recent actions first
            for (int i = transactionHistory.size() - 1; i >= 0; i--) {
                System.out.println("- " + transactionHistory.get(i));
            }
            System.out.println("------------------------------------------\n");
        }
    }

    public static void main(String[] args) {
        boolean running = true;

        // Loop runs continuously until the user chooses to exit (Option 6)
        while (running) {
            System.out.println(">>>> INVENTORY MANAGEMENT SYSTEM 3.0 <<<<");
            System.out.println("1. Add Item");
            System.out.println("2. View Inventory");
            System.out.println("3. Update Quantity");
            System.out.println("4. Remove Item");
            System.out.println("5. View Recent Activity Log");
            System.out.println("6. Exit");

            // Using safe input reader for menu choices as well
            int choice = getSafeIntInput("Enter your choice: ");

            switch (choice) {
                case 1 -> addItem();
                case 2 -> viewInventory();
                case 3 -> updateQuantity();
                case 4 -> removeItem();
                case 5 -> viewRecentTransactions();
                case 6 -> {
                    System.out.println("Exiting......Goodbye!");
                    running = false;
                }
                default -> System.out.println("✗ Invalid Choice! Please enter a number between 1 and 6.\n");
            }
        }
    }
}