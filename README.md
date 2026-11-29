# Cold Storage Warehouse Management System

A console-based Java application designed to manage food crate inventory, storage rack allocation, expiry tracking, and retail shop orders in a cold-storage warehouse.

The system uses Object-Oriented Programming and Java Collections Framework to organize warehouse operations, prioritize crates based on expiry dates, and manage order fulfilment and revenue.

## Features

- **Crate Management:** Add and maintain food crate details, including crate ID, item name, quantity, expiry days, and unit price.
- **Storage Rack Allocation:** Automatically allocate incoming crates to available storage racks based on capacity.
- **FEFO Inventory Management:** Prioritize crates with the earliest expiry dates using PriorityQueue (First Expired, First Out).
- **Order Fulfilment:** Process shop orders by distributing requested quantities across multiple crates.
- **Partial Order Fulfilment:** Handle orders when the available stock is insufficient to fulfil the complete request.
- **Automatic Expiry Tracking:** Simulate the passage of days, update expiry values, and remove expired crates.
- **Rack Transfer:** Transfer crates between storage racks when space is available.
- **Expiry Alerts:** Identify crates that are approaching their expiry dates.
- **Crate Search:** Search for crates using their unique IDs and view their current status and location.
- **Revenue Management:** Calculate order bills, track rack-wise revenue, and monitor losses caused by expired stock.
- **Warehouse Dashboard:** Display rack capacity, available inventory, total revenue, and expired stock losses.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
- PriorityQueue
- ArrayList
- HashMap
- Iterator
- Comparable Interface
- Scanner for console input

## Project Structure

```text
Cold-Storage-Warehouse-Management-System/
│
├── entity/
│   ├── Crate.java
│   ├── StorageRack.java
│   └── StoreOrder.java
│
├── logic/
│   └── WareHouseManager.java
│
├── main/
│   └── WareHouseApp.java
│
└── README.md
```

## Warehouse Configuration

- Number of storage racks: 4
- Rack IDs: RACK-1, RACK-2, RACK-3, RACK-4
- Maximum capacity per rack: 5 crates
- Inventory allocation strategy: First Expired, First Out (FEFO)
- Order processing: Full and partial fulfilment

## Core Java Concepts

**1. Object-Oriented Programming**

Used separate classes for crates, storage racks, store orders, and warehouse management to organize application responsibilities.

**2. Comparable Interface**

Implemented Comparable in the Crate class to prioritize crates based on the lowest remaining expiry days, followed by crate ID.

**3. PriorityQueue**

Used PriorityQueue to retrieve the earliest-expiring matching crates first during order fulfilment.

**4. ArrayList**

Used ArrayList to maintain and manage the warehouse storage racks.

**5. HashMap**

Used HashMap for crate ID lookup, crate location tracking, and item-wise inventory aggregation.

**6. Iterator**

Used Iterator to safely remove expired crates from storage collections.

## How to Run

### Prerequisites
- Java JDK installed.
- VS Code or any Java-supported IDE.

### Compile

Open the terminal in the project root directory and execute:

```bash
javac -d out entity/*.java logic/*.java main/*.java
```

### Run

```bash
java -cp out main.WareHouseApp
```

## Sample Order Scenario

A retail shop named FreshMart requests 25 units of Milk.

| Crate ID | Available Quantity | Expiry |
|---|---:|---:|
| 101 | 20 units | 4 days |
| 102 | 15 units | 1 day |

The system follows FEFO:

- Selects Crate 102 first and dispatches 15 units.
- Removes the empty crate from its storage rack.
- Selects Crate 101 and dispatches the remaining 10 units.
- Updates inventory and rack revenue.

**Expected Result:**
- Requested Quantity: 25 units
- Fulfilled Quantity: 25 units
- Total Bill: ₹1,250
- Order Status: FULFILLED
- Remaining Stock in Crate 101: 10 units

## Future Enhancements

- MySQL database integration for persistent inventory and order records.
- Graphical User Interface for warehouse operations.
- Multiple warehouse management.
- Supplier and customer management.
- Automated stock replenishment.

## Author

**Dhanalakshmi M**

Electronics and Communication Engineering Student
