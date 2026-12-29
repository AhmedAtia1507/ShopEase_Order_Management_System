# ShopEase Order Management System

A menu-driven console application for managing the orders of the ShopEase store. Staff can view products, create orders, add or remove items, pay (Cash on Delivery, Card or Wallet), ship, deliver and cancel orders. All data lives in memory and is lost when the program closes.

## Java version

Written and tested with Java 25 (JDK 25). No external libraries are needed.

## How to compile and run

From the root of this repository:

```
cd ShopEase_Order_Management_System
javac -d bin -sourcepath src src/Main.java
java -cp bin Main
```

- `-d bin` creates a directory to add all the generated `.class` files in it (otherwise the files will be generated in the same directory as the `.java` file)
- `sourcepath src` tells the java compiler that all the source files needed for compiling Main.java are in `src` directory
- `-cp bin` points the JVM to the `.class` files' location

## Project structure

All source files are in `ShopEase_Order_Management_System/src`:

| Path | Contents |
|---|---|
| `Main.java` | Console menu, the only class that reads input and prints output |
| `enums` | `OrderStatus` and the allowed status changes |
| `classes/products` | `Product`, `RegularProduct`, `BulkProduct`, `FragileProduct` |
| `classes/orderItem` | `OrderItem`, one line of an order |
| `classes/paymentMethods` | `PaymentMethod`, `CashOnDelivery`, `CardPayment`, `WalletPayment` |
| `classes/order` | `Order`, with the business rules |
| `classes/store` | `Store`, with the catalog and all orders |
| `classes/utils` | Small helpers for validation and reading numbers |

## Sample run

`sample-run.txt` contains the output of one full session, including a successful payment with each payment method, declined payments, a cancellation with a refund and several error messages.

## Known issues

- The menu expects interactive input. If the input is closed without choosing `0` (for example with Ctrl+Z or when piping a file that does not end with `0`), the program keeps printing the menu until it is stopped with Ctrl+C.
