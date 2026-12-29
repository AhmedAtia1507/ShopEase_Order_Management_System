import classes.order.Order;
import classes.orderItem.OrderItem;
import classes.paymentMethods.CardPayment;
import classes.paymentMethods.CashOnDelivery;
import classes.paymentMethods.PaymentMethod;
import classes.paymentMethods.WalletPayment;
import classes.products.Product;
import classes.store.Store;
import classes.utils.UserInputHelpers;
import enums.OrderStatus;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void viewAllProducts(Store store) {
        System.out.println( "--- Product Catalog ---" );
        System.out.printf(
                "%-8s %-20s %12s    %-20s%n",
                "ID", "Name", "Price", "Pricing"
        );
        for (Product product : store.getCatalog()) {
            System.out.printf(
                    "%-8s %-20s %12.2f    %-20s\n",
                    product.getId(),
                    product.getName(),
                    product.getBasePrice(),
                    product.getPricingNote()
            );
        }
    }
    public static void createNewOrder (
            Scanner inputScanner,
            Store store
    ) {
        System.out.print( "Please enter the customer name: " );
        String customerName = inputScanner.nextLine();

        try {
            Order newOrder = store.createOrder(customerName);
            System.out.println( "Order " + newOrder.getOrderId() + " created for " + newOrder.getCustomerName() + ". Status: " + newOrder.getStatus() );
        }
        catch ( IllegalArgumentException error ) {
            System.out.println( "Error: " + error.getMessage() );
        }
    }
    public static Order getOrderFromUser (
            Scanner inputScanner,
            Store store
    ) {
        System.out.print( "Please enter the order ID: " );
        String orderId = inputScanner.nextLine().trim();
        Order order;

        try {
            order = store.findOrder(orderId);
        }
        catch ( IllegalArgumentException error ) {
            System.out.println( "Error: " + error.getMessage() );
            return null;
        }
        return order;
    }
    public static Product getProductFromUser (
            Scanner inputScanner,
            Store store
    ) {
        viewAllProducts(store);
        System.out.print( "Please enter the product ID: " );
        String productId = inputScanner.nextLine().trim();
        Product product;
        try {
            product = store.findProduct(productId);
        }
        catch ( IllegalArgumentException error ) {
            System.out.println( "Error: " + error.getMessage() );
            return null;
        }
        return product;
    }
    public static void addProductToOrder (
            Scanner inputScanner,
            Store store
    ) {
        Order currentOrder = getOrderFromUser(inputScanner, store);
        if ( currentOrder == null ) {
            return;
        }

        Product productToBeAdded = getProductFromUser(inputScanner, store);
        if ( productToBeAdded == null ) {
            return;
        }

        System.out.print( "Please enter the quantity you wish to add: " );
        int orderQuantity;
        try {
            orderQuantity = UserInputHelpers.getIntegerValueFromUser(inputScanner);
        }
        catch ( NumberFormatException error ) {
            System.out.println( "Error: Please enter a valid number" );
            return;
        }
        catch (Exception e) {
            System.out.println( "Error: Unexpected Error occurred!!" );
            return;
        }

        OrderItem createdItem;
        try {
            createdItem = currentOrder.addItem(productToBeAdded, orderQuantity);
        }
        catch ( IllegalArgumentException | IllegalStateException error ) {
            System.out.println( "Error: " + error.getMessage() );
            return;
        }

        System.out.print( "Added " + orderQuantity + " x " + createdItem.getProduct().getName());
        System.out.print( " to " + currentOrder.getOrderId() + ". Now: quantity " + createdItem.getQuantity() );
        System.out.print( ", line total " + String.format("%.2f", createdItem.getTotal()) );
        System.out.println();
    }

    public static void removeProductFromOrder (
            Scanner inputScanner,
            Store store
    ) {
        Order currentOrder = getOrderFromUser(inputScanner, store);
        if ( currentOrder == null ) {
            return;
        }

        Product productToBeRemoved = getProductFromUser(inputScanner, store);
        if ( productToBeRemoved == null ) {
            return;
        }

        try {
            currentOrder.removeItem( productToBeRemoved.getId() );
        }
        catch ( IllegalArgumentException | IllegalStateException error ) {
            System.out.println( "Error: " + error.getMessage() );
            return;
        }

        System.out.print( "Removed " + productToBeRemoved.getId() + " from " + currentOrder.getOrderId());
        System.out.print( ". New total: " + String.format("%.2f", currentOrder.calculateTotal()) );
        System.out.println();
    }

    public static void viewOrderDetails (
            Scanner inputScanner,
            Store store
    ) {
        Order currentOrder = getOrderFromUser(inputScanner, store);
        if ( currentOrder == null ) {
            return;
        }

        System.out.println( String.valueOf('-').repeat(50) );
        System.out.printf (
                "Order: %-15s Customer: %s%n",
                currentOrder.getOrderId(),
                currentOrder.getCustomerName()
        );
        System.out.println( "Status: " + currentOrder.getStatus() + " (" + currentOrder.getStatus().getLabel() + ")" );
        System.out.println( String.valueOf('-').repeat(50) );
        System.out.printf(
                "%-1s %-20s %8s   %-12s%n",
                "#", "Product", "Qty", "Line Total"
        );
        List<OrderItem> orderProducts = currentOrder.getItems();
        for ( int index = 0; index < orderProducts.size(); index++ ) {
            System.out.printf(
                    "%d %-20s %8d %12.2f%n",
                    ( index + 1 ),
                    orderProducts.get(index).getProduct().getName(),
                    orderProducts.get(index).getQuantity(),
                    orderProducts.get(index).getTotal()
            );
        }
        if ( orderProducts.isEmpty() ) {
            System.out.println( "(no items yet)" );
        }
        System.out.println( String.valueOf('-').repeat(50) );
        System.out.println( "Order Total: " + String.format("%.2f", currentOrder.calculateTotal()) );

        if ( !currentOrder.getPaymentMethodName().isBlank() ) {
            System.out.println("Paid with: " + currentOrder.getPaymentMethodName() );
            System.out.println( "Fee: " + String.format("%.2f", currentOrder.getPaymentFee()) + " | Amount charged: " + String.format("%.2f", currentOrder.getAmountPaid()) );
        }
    }
    public static void payForOrder (
            Scanner inputScanner,
            Store store
    ) {
        Order currentOrder = getOrderFromUser(inputScanner, store);
        if ( currentOrder == null ) {
            return;
        }
        System.out.println( "Found order total = " + String.format("%.2f", currentOrder.calculateTotal() ) );

        System.out.println( "Please select the payment method:" );
        System.out.println( "  1. Cash on Delivery" );
        System.out.println( "  2. Card" );
        System.out.println( "  3. Wallet" );
        System.out.print( "Please enter your choice: " );
        int userChoice;

        try {
            userChoice = UserInputHelpers.getIntegerValueFromUser(inputScanner);
        }
        catch ( NumberFormatException e ) {
            System.out.println( "Error: Please enter a valid number" );
            return;
        }
        catch (Exception e) {
            System.out.println( "Error: Unexpected Error occurred!!" );
            return;
        }
        PaymentMethod paymentMethod;
        try {
            switch (userChoice) {
                case 1 -> paymentMethod = new CashOnDelivery();
                case 2 -> {
                    System.out.print( "Please enter the card holder name: " );
                    String cardHolderName = inputScanner.nextLine().trim();

                    System.out.print( "Please enter the card number: " );
                    String cardNumber = inputScanner.nextLine().trim();

                    System.out.print( "Please enter the card's available limit: " );
                    double availableLimit;
                    try {
                        availableLimit = UserInputHelpers.getDoubleValueFromUser(inputScanner);
                    }
                    catch ( NumberFormatException error ) {
                        System.out.println( "Error: Please enter a valid number" );
                        return;
                    }
                    catch (Exception e) {
                        System.out.println( "Error: Unexpected Error occurred!!" );
                        return;
                    }

                    paymentMethod = new CardPayment(cardHolderName, cardNumber, availableLimit);
                }
                case 3 -> {
                    System.out.print( "Please enter the customer's phone number: " );
                    String phoneNumber = inputScanner.nextLine().trim();

                    System.out.print( "Please enter the wallet's balance: ");
                    double balance;
                    try {
                        balance = UserInputHelpers.getDoubleValueFromUser(inputScanner);
                    }
                    catch ( NumberFormatException error ) {
                        System.out.println( "Error: Please enter a valid number" );
                        return;
                    }
                    catch (Exception e) {
                        System.out.println( "Error: Unexpected Error occurred!!" );
                        return;
                    }

                    paymentMethod = new WalletPayment(phoneNumber, balance);
                }
                default -> {
                    System.out.println("Error: Invalid option. Please choose a number from the menu");
                    return;
                }
            }
        }
        catch ( IllegalArgumentException error ) {
            System.out.println( "Error: " + error.getMessage() );
            return;
        }

        try {
            if ( currentOrder.pay(paymentMethod) ) {
                System.out.println( "Payment Successful with " + currentOrder.getPaymentMethodName() );
                System.out.print( "Order total: " + String.format("%.2f", currentOrder.calculateTotal()) + " | " );
                System.out.print( "Fee: " + String.format( "%.2f", currentOrder.getPaymentFee() ) + " | " );
                System.out.print( "Amount charged: " + String.format( "%.2f", currentOrder.getAmountPaid() ) );
                System.out.println();

                System.out.println( "Order " + currentOrder.getOrderId() + " is now " + currentOrder.getStatus() );
            }
            else {
                System.out.print( "Payment declined by " + paymentMethod.getName() );
                System.out.print(". Order " + currentOrder.getOrderId() + " is still " + currentOrder.getStatus() );
                System.out.println();
            }
        }
        catch ( IllegalArgumentException | IllegalStateException error ) {
            System.out.println( "Error: " + error.getMessage() );
        }
    }
    public static void shipOrder(
            Scanner inputScanner,
            Store store
    ) {
        Order currentOrder = getOrderFromUser(inputScanner, store);
        if ( currentOrder == null ) {
            return;
        }

        try {
            currentOrder.ship();
            System.out.println( "Order " + currentOrder.getOrderId() + " is now " + currentOrder.getStatus() );
        }
        catch (IllegalStateException error) {
            System.out.println( "Error: " + error.getMessage() );
            System.out.println( "Order " + currentOrder.getOrderId() + " is still " + currentOrder.getStatus() );
        }
    }
    public static void markOrderAsDelivered(
            Scanner inputScanner,
            Store store
    ) {
        Order currentOrder = getOrderFromUser(inputScanner, store);
        if ( currentOrder == null ) {
            return;
        }

        try {
            currentOrder.deliver();
            System.out.println( "Order " + currentOrder.getOrderId() + " is now " + currentOrder.getStatus() );
        }
        catch (IllegalStateException error) {
            System.out.println( "Error: " + error.getMessage() );
            System.out.println( "Order " + currentOrder.getOrderId() + " is still " + currentOrder.getStatus() );
        }
    }
    public static void cancelOrder(
            Scanner inputScanner,
            Store store
    ) {
        Order currentOrder = getOrderFromUser(inputScanner, store);
        if ( currentOrder == null ) {
            return;
        }

        try {
            double refundedAmount = currentOrder.cancel();
            System.out.println( "Order " + currentOrder.getOrderId() + " is cancelled successfully" );
            if ( refundedAmount > 0.0 ) {
                System.out.print( "Refund: " + String.format("%.2f", refundedAmount) );
                System.out.println( " (the payment fee of " + String.format("%.2f", currentOrder.getPaymentFee()) + " is not refunded)" );
            }
            else {
                System.out.println( "No refund is needed" );
            }
        }
        catch (IllegalStateException error) {
            System.out.println( "Error: " + error.getMessage() );
            System.out.println( "Order " + currentOrder.getOrderId() + " cannot be cancelled" );
        }
    }
    public static void viewAllOrders(
            Store store
    ) {
        List<Order> orders = store.getAllOrders();
        if ( orders.isEmpty() ) {
            System.out.println( "No orders yet in our system" );
            return;
        }

        System.out.println( "--- All Orders ---" );
        System.out.printf(
                "%-12s %-20s %12s %12s     %-12s%n",
                "Order ID", "Customer", "Lines", "Total", "Status"
        );

        for (Order order : orders) {
            System.out.printf(
                    "%-12s %-20s %12d %12.2f     %-12s%n",
                    order.getOrderId(),
                    order.getCustomerName(),
                    order.getItems().size(),
                    order.calculateTotal(),
                    order.getStatus()
            );
        }
    }
    public static void main (String[] args) {
        Store store = new Store();
        Scanner inputScanner = new Scanner( System.in );

        int userChoice;
        do {
            System.out.println( "===== ShopEase Order Manager =====" );
            System.out.println( "1. View products" );
            System.out.println( "2. Create new order" );
            System.out.println( "3. Add product to order" );
            System.out.println( "4. Remove product from order" );
            System.out.println( "5. View order details" );
            System.out.println( "6. Pay for order" );
            System.out.println( "7. Ship order" );
            System.out.println( "8. Mark order as delivered" );
            System.out.println( "9. Cancel order" );
            System.out.println( "10. View all orders" );
            System.out.println( "0. Exit" );
            System.out.println( "==================================" );

            System.out.print( "Please enter your choice: ");
            try {
                userChoice = UserInputHelpers.getIntegerValueFromUser(inputScanner);
                if ( userChoice == 0 ) {
                    System.out.println( "Thank you for using our program!!!" );
                    break;
                }

                switch ( userChoice ) {
                    case 1 -> viewAllProducts(store);
                    case 2 -> createNewOrder(inputScanner, store);
                    case 3 -> addProductToOrder(inputScanner, store);
                    case 4 -> removeProductFromOrder(inputScanner, store);
                    case 5 -> viewOrderDetails(inputScanner, store);
                    case 6 -> payForOrder(inputScanner, store);
                    case 7 -> shipOrder(inputScanner, store);
                    case 8 -> markOrderAsDelivered(inputScanner, store);
                    case 9 -> cancelOrder(inputScanner, store);
                    case 10 -> viewAllOrders(store);
                    default -> System.out.println("Error: Invalid option. Please choose a number from the menu");
                }
            }
            catch ( NumberFormatException e ) {
                System.out.println( "Error: Please enter a valid number" );
            }
            catch (Exception e) {
                System.out.println( "Error: Unexpected Error occurred!!" );
            }
        } while ( true );
        inputScanner.close();
    }
}
