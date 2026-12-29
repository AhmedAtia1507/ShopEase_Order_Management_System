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
- `-sourcepath src` tells the java compiler that all the source files needed for compiling Main.java are in `src` directory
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

## Design notes

- I first used `HashMap` so that finding products and orders by ID takes O(1) time on average.
- However, `HashMap` does not guarantee insertion order, because entries are placed according to their hash. This affected `getCatalog()`, `getAllOrders()` and `getItems()`.
- After some search, I switched to `LinkedHashMap`, which has the same average lookup time but also keeps insertion order. Besides the usual `hash`, `key`, `value` and `next`, each entry has two extra references:
    - `before`: the entry added before this one
    - `after`: the entry added after this one
- This uses more memory, but fixes the order issue.