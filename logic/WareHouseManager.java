
package logic;

import entity.*;
import java.util.*;

public class WareHouseManager {

    private ArrayList<StorageRack> racks;
    private HashMap<Integer, Crate> allCrates;
    private HashMap<Integer, String> crateLocations;

    private double totalRevenue;
    private double expiredLoss;

    public WareHouseManager() {

        racks = new ArrayList<>();
        allCrates = new HashMap<>();
        crateLocations = new HashMap<>();

        racks.add(new StorageRack("RACK-1", 5));
        racks.add(new StorageRack("RACK-2", 5));
        racks.add(new StorageRack("RACK-3", 5));
        racks.add(new StorageRack("RACK-4", 5));

        totalRevenue = 0.0;
        expiredLoss = 0.0;
    }

    // 1. Add incoming crate

    public void addIncomingCrate(Crate crate) {

        int id = crate.getcrateId();

        if (allCrates.containsKey(id)) {
            System.out.println("Duplicate Crate ID!");
            return;
        }

        if (crate.getquantity() <= 0 ||
            crate.getdaysUntilExpiry() <= 0 ||
            crate.getUnitPrice() < 0) {
            System.out.println("Invalid crate details!");
            return;
        }

        for (StorageRack rack : racks) {

            if (rack.hasSpace()) {

                rack.addCrate(crate);

                allCrates.put(id, crate);
                crateLocations.put(id, rack.getRackId());

                System.out.println("Crate stored in " + rack.getRackId());
                return;
            }
        }

        System.out.println("All storage racks are full!");
    }

    // 2. Fulfill store order using FEFO

    public void fulfillOrder(StoreOrder order) {

        PriorityQueue<Crate> matchingCrates = new PriorityQueue<>();

        // Collect matching crates from all racks

        for (StorageRack rack : racks) {

            for (Crate crate : rack.getCrates()) {

                if (crate.getstatus().equals("STORED") &&
                    crate.getitemName().equalsIgnoreCase(order.getRequestItem())) {

                    matchingCrates.add(crate);
                }
            }
        }

        int remaining = order.getRequestedQuantity();
        int fulfilled = 0;
        double bill = 0.0;

        // Process earliest expiring crates first

        while (!matchingCrates.isEmpty() && remaining > 0) {

            Crate crate = matchingCrates.poll();

            StorageRack currentRack = findRackContaining(crate.getcrateId());

            if (currentRack == null) {
                continue;
            }

            int available = crate.getquantity();
            int taken = Math.min(available, remaining);

            double amount = taken * crate.getUnitPrice();

            crate.setQuantity(available - taken);

            remaining -= taken;
            fulfilled += taken;
            bill += amount;

            currentRack.addRevenue(amount);
            totalRevenue += amount;

            System.out.println("Taken " + taken + " units from Crate ID: "
                    + crate.getcrateId());

            // Remove empty crate and free its rack slot

            if (crate.getquantity() == 0) {

                currentRack.getCrates().remove(crate);

                crate.setStatus("DISPATCHED");
                crateLocations.put(crate.getcrateId(), "DISPATCHED");

                System.out.println("Crate " + crate.getcrateId()
                        + " completely dispatched.");
            }
        }

        order.setfullfilledQuantity(fulfilled);
        order.setTotalBill(bill);

        if (fulfilled == order.getRequestedQuantity()) {
            order.setOrderStatus("FULFILLED");
        }
        else if (fulfilled > 0) {
            order.setOrderStatus("PARTIAL");
        }
        else {
            order.setOrderStatus("PENDING");
        }

        System.out.println("\nOrder Processing Result");
        System.out.println("-----------------------");
        System.out.println("Requested Quantity: " + order.getRequestedQuantity());
        System.out.println("Fulfilled Quantity: " + fulfilled);
        System.out.println("Remaining Quantity: " + remaining);
        System.out.println("Total Bill: Rs. " + bill);
        System.out.println("Order Status: " + order.getOrderStatus());
    }

    // Helper method to find rack containing a crate

    private StorageRack findRackContaining(int crateId) {

        for (StorageRack rack : racks) {

            for (Crate crate : rack.getCrates()) {

                if (crate.getcrateId() == crateId) {
                    return rack;
                }
            }
        }

        return null;
    }

    // 3. Simulate next day

    public void simulateNextDay() {

        System.out.println("\nSimulating next day...");

        for (StorageRack rack : racks) {

            PriorityQueue<Crate> crates = rack.getCrates();

            // Expiry values affect PriorityQueue ordering.
            // Rebuild the queue after updating them.

            ArrayList<Crate> updatedCrates = new ArrayList<>(crates);

            crates.clear();

            for (Crate crate : updatedCrates) {
                crate.decrementExpiryDay();
                crates.add(crate);
            }
        }

        purgeExpiredStock();

        System.out.println("One day simulation completed.");
    }

    // 4. Remove expired crates

    public void purgeExpiredStock() {

        for (StorageRack rack : racks) {

            Iterator<Crate> iterator = rack.getCrates().iterator();

            while (iterator.hasNext()) {

                Crate crate = iterator.next();

                if (crate.getdaysUntilExpiry() <= 0) {

                    double loss = crate.getquantity() * crate.getUnitPrice();

                    expiredLoss += loss;

                    crate.setStatus("EXPIRED");
                    crateLocations.put(crate.getcrateId(), "EXPIRED");

                    iterator.remove();

                    System.out.println("Expired Crate Removed: "
                            + crate.getcrateId());

                    System.out.println("Expired Loss: Rs. " + loss);
                }
            }
        }
    }

    // 5. Transfer crate between racks

    public void transferCrate(int crateId, String targetRackId) {

        Crate selectedCrate = allCrates.get(crateId);

        if (selectedCrate == null ||
            !selectedCrate.getstatus().equals("STORED")) {

            System.out.println("Active crate not found!");
            return;
        }

        StorageRack sourceRack = findRackContaining(crateId);
        StorageRack targetRack = null;

        for (StorageRack rack : racks) {

            if (rack.getRackId().equalsIgnoreCase(targetRackId)) {
                targetRack = rack;
                break;
            }
        }

        if (sourceRack == null || targetRack == null) {
            System.out.println("Invalid rack!");
            return;
        }

        if (sourceRack == targetRack) {
            System.out.println("Crate is already in this rack.");
            return;
        }

        if (!targetRack.hasSpace()) {
            System.out.println("Target rack is full!");
            return;
        }

        sourceRack.getCrates().remove(selectedCrate);

        targetRack.addCrate(selectedCrate);

        crateLocations.put(crateId, targetRack.getRackId());

        System.out.println("Crate transferred successfully!");
    }

    // 6. Expiring soon alert

    public void getExpiringSoonAlert(int days) {

        PriorityQueue<Crate> expiringCrates = new PriorityQueue<>();

        for (StorageRack rack : racks) {

            for (Crate crate : rack.getCrates()) {

                if (crate.getdaysUntilExpiry() <= days) {
                    expiringCrates.add(crate);
                }
            }
        }

        if (expiringCrates.isEmpty()) {
            System.out.println("No crates expiring within " + days + " days.");
            return;
        }

        System.out.println("\nCrates Expiring Soon:");

        while (!expiringCrates.isEmpty()) {
            System.out.println(expiringCrates.poll());
        }
    }

    // 7. Search crate by ID

    public void findCrateById(int crateId) {

        Crate crate = allCrates.get(crateId);

        if (crate == null) {
            System.out.println("Crate not found!");
            return;
        }

        System.out.println("\nCrate Details");
        System.out.println("-------------");
        System.out.println(crate);

        System.out.println("Current Location: "
                + crateLocations.get(crateId));
    }

    // 8. Warehouse dashboard

    public void printWarehouseDashboard() {

        HashMap<String, Integer> itemStock = new HashMap<>();

        int totalSlots = 0;
        int availableSlots = 0;

        System.out.println("\n========== WAREHOUSE DASHBOARD ==========");

        for (StorageRack rack : racks) {

            totalSlots += rack.getMaxCrates();
            availableSlots += rack.getAvailableSlots();

            System.out.println("\nRack ID: " + rack.getRackId());
            System.out.println("Maximum Capacity: " + rack.getMaxCrates());
            System.out.println("Available Slots: " + rack.getAvailableSlots());
            System.out.println("Rack Revenue: Rs. "
                    + rack.getTotalRackRevenue());

            for (Crate crate : rack.getCrates()) {

                String item = crate.getitemName();

                itemStock.put(
                    item,
                    itemStock.getOrDefault(item, 0) + crate.getquantity()
                );
            }
        }

        System.out.println("\n---------- ITEM STOCK ----------");

        for (String item : itemStock.keySet()) {
            System.out.println(item + " : " + itemStock.get(item) + " units");
        }

        System.out.println("\n---------- OVERALL SUMMARY ----------");

        System.out.println("Total Rack Slots: " + totalSlots);
        System.out.println("Available Slots: " + availableSlots);
        System.out.println("Occupied Slots: " + (totalSlots - availableSlots));
        System.out.println("Total Revenue: Rs. " + totalRevenue);
        System.out.println("Expired Stock Loss: Rs. " + expiredLoss);

        System.out.println("=========================================");
    }
}
