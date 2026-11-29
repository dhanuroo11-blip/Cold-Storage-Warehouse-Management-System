
package main;

import entity.*;
import logic.WareHouseManager;
import java.util.Scanner;

public class WareHouseApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        WareHouseManager manager = new WareHouseManager();

        int choice;

        do {

            System.out.println("\n========== COLD STORAGE WAREHOUSE ==========");
            System.out.println("1. Receive New Supplier Crate");
            System.out.println("2. Place & Fulfill Shop Order");
            System.out.println("3. Simulate Next Day");
            System.out.println("4. Check Expiring Soon Items");
            System.out.println("5. Transfer Crate Between Racks");
            System.out.println("6. Search Crate by ID");
            System.out.println("7. View Warehouse Dashboard");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:

                    System.out.print("Enter Crate ID: ");
                    int crateId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Item Name: ");
                    String itemName = sc.nextLine();

                    System.out.print("Enter Quantity: ");
                    int quantity = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Expiry Days: ");
                    int expiry = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Unit Price: ");
                    double price = Double.parseDouble(sc.nextLine());

                    Crate crate = new Crate(
                        crateId,
                        itemName,
                        quantity,
                        expiry,
                        price
                    );

                    manager.addIncomingCrate(crate);

                    break;

                case 2:

                    System.out.print("Enter Order ID: ");
                    int orderId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Shop Name: ");
                    String shopName = sc.nextLine();

                    System.out.print("Enter Requested Item: ");
                    String requestedItem = sc.nextLine();

                    System.out.print("Enter Requested Quantity: ");
                    int requestedQuantity = Integer.parseInt(sc.nextLine());

                    if (requestedQuantity <= 0) {
                        System.out.println("Quantity must be positive!");
                        break;
                    }

                    StoreOrder order = new StoreOrder(
                        orderId,
                        shopName,
                        requestedItem,
                        requestedQuantity
                    );

                    manager.fulfillOrder(order);

                    System.out.println("\nFinal Order Details:");
                    System.out.println(order);

                    break;

                case 3:

                    manager.simulateNextDay();

                    break;

                case 4:

                    System.out.print("Show crates expiring within how many days? ");
                    int days = Integer.parseInt(sc.nextLine());

                    if (days < 0) {
                        System.out.println("Enter a valid number of days!");
                        break;
                    }

                    manager.getExpiringSoonAlert(days);

                    break;

                case 5:

                    System.out.print("Enter Crate ID: ");
                    int transferId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Target Rack ID: ");
                    String targetRack = sc.nextLine();

                    manager.transferCrate(transferId, targetRack);

                    break;

                case 6:

                    System.out.print("Enter Crate ID to search: ");
                    int searchId = Integer.parseInt(sc.nextLine());

                    manager.findCrateById(searchId);

                    break;

                case 7:

                    manager.printWarehouseDashboard();

                    break;

                case 8:

                    System.out.println("Exiting Warehouse Management System...");

                    break;

                default:

                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 8);

        sc.close();
    }
}
