import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InventoryItem[] items = new InventoryItem[3];
        items[0] = new InventoryItem();
        items[0].setItemName("Sample A");
        items[0].setMaxStockCapacity(120);
        items[1] = new InventoryItem("Sample B", 40, 100);
        items[2] = new InventoryItem("Sample C", 40, 100);

        for (int j = 0; j < items.length; j++) {
            System.out.println(items[j]);
        }



        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Display all\n2. restock\n3. sell\n4. Check stockQuantity\n5. Change maxStockCapacity\n0. Exit");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input.");
                sc.next();
                choice = -1;
                continue;
            }
            choice = sc.nextInt();

            if (choice == 1) {
                for (InventoryItem item : items) System.out.println(item);
            } else if (choice >= 2 && choice <= 5) {
                System.out.print("ID: ");
                if (!sc.hasNextInt()) { sc.next(); continue; }
                int searchId = sc.nextInt();

                InventoryItem selected = null;
                for (InventoryItem item : items) {
                    if (item.getItemId() == searchId) {
                        selected = item;
                        break;
                    }
                }
                if (selected == null) {
                    System.out.println("Object not found.");
                    continue;
                }

                if (choice == 4) {
                    System.out.println("State: " + selected.getStockQuantity());
                } else {
                    System.out.print("Value: ");
                    if (!sc.hasNextInt()) { sc.next(); continue; }
                    int val = sc.nextInt();
                    if (choice == 2) System.out.println(selected.restock(val) ? "Accepted" : "Rejected");
                    if (choice == 3) System.out.println(selected.sell(val) ? "Accepted" : "Rejected");
                    if (choice == 5) {
                        int old = selected.getMaxStockCapacity();
                        selected.setMaxStockCapacity(val);
                        System.out.println(selected.getMaxStockCapacity() != old ? "Accepted" : "Rejected");
                    }
                }
            }
        } while (choice != 0);
        sc.close();
    }
}