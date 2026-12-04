# Corner Slicers Deli — Deli Ordering App

A command-line deli ordering application built in Java. Customers can browse a menu,
build an order item by item, check out with payment (exact, with change, or short),
and save or cancel their order. Completed orders are recorded as receipts and
persisted to a pipe-delimited `.psv` file when the program exits.

The app is **reconfigurable for any deli** — only the deli name, address, phone
number, and receipt file name need to be changed (see [Reconfiguring for Another Deli](#reconfiguring-for-another-deli)).

## Features

- **Menu** — three product types, each with customizable options:
    - Sandwiches (flavors, sizes)
    - Drinks (flavors/sizes)
    - Chips (flavors/sizes)
    - Toppings with per-item pricing
- **Order management** — start new orders, add items, view order totals, cancel
  orders, and check out
- **Checkout** — enter a payment amount; the app handles exact payment, change due,
  and insufficient payment
- **Receipts** — each completed order produces a formatted receipt, and all
  receipts are appended to a `.psv` receipts file on exit
- **Deli info** — the deli's name, address, and phone number are read from the
  receipts file and displayed throughout the app
- **Unit tests** — JUnit tests covering sandwiches, drinks, chips, and toppings

## Requirements

- **Java 17** (JDK)
- **Maven** (any recent 3.x version)

## Getting Started

Open the project in IntelliJ IDEA (or another IDE) and run
`Main.java` directly.

## Project Structure

```
Capstone2/
├── pom.xml                       # Maven build config (Java 17, JUnit)
├── docs/
│   └── DeliAppUMLDiagramAndFlowchart.pdf   # UML diagram & flowchart
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── Main.java         # Entry point
│   │   │   ├── UserInterface.java# CLI menu loop, order & checkout flow
│   │   │   ├── Deli.java         # Deli model: name/address/phone, orders, receipts
│   │   │   ├── DeliFileManager.java  # Reads deli info, writes receipts to file
│   │   │   ├── Order.java
│   │   │   ├── Receipt.java
│   │   │   ├── Sandwich.java
│   │   │   ├── Drink.java
│   │   │   ├── Chips.java
│   │   │   ├── Toppings.java
│   │   │   └── Helpers/ColorCodes.java   # ANSI color output
│   │   └── resources/
│   │       └── CornerSlicersDeliReceipts.psv   # Deli info + saved receipts
│   └── test/
│       └── java/
│           ├── SandwichTest.java
│           ├── DrinkTest.java
│           ├── ChipsTest.java
│           └── ToppingsTest.java
└── target/                       # Build output
```

## Receipt File Format

Receipts are stored in `src/main/resources/CornerSlicersDeliReceipts.psv` — a
pipe-delimited (`.psv`) file.

- **Line 1** holds the deli's identifying information, which the app reads at
  startup:

  ```
  name|address|phone
  ```

  (e.g. `Corner Slicers Deli|123 Main St|555-1234`)

- **Subsequent lines** are the receipts appended at program exit.

## Reconfiguring for Another Deli

The app ships configured for *Corner Slicers Deli*, but can be pointed at any
deli. To change it:

1. **Create a new receipts file** for your deli, e.g.
   `src/main/resources/JoesDeliReceipts.psv`, and put the deli info on the first
   line, pipe-delimited:

   ```
   Joe's Deli|456 Oak Ave|555-9876
   ```

2. **Update `DeliFileManager.java`** — the file path is hardcoded in two places
   and both must match the new file:
    - `getDeli()` — the `FileReader` path used to read the deli info at startup
    - `writeToReceipts()` — the path receipts are appended to on exit

3. Start the app as usual. The deli name, address, and
   phone displayed everywhere will come from the first line of your new file.

