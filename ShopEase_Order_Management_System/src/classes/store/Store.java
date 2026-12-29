package classes.store;

import classes.order.Order;
import classes.products.BulkProduct;
import classes.products.FragileProduct;
import classes.products.Product;
import classes.products.RegularProduct;
import classes.utils.CommonArgsChecks;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Store {
    private final static String ORDER_ID_PREFIX = "ORD-";
    private final static int INITIAL_ORDER_NUMBER = 1001;

    private final Map<String, Product> catalog;
    private final Map<String, Order> orders;
    private int nextOrderNumber;

    public Store() {
        this.catalog = new LinkedHashMap<>();
        this.catalog.put( "P1", new RegularProduct("P1", "Wireless Mouse", 350.0) );
        this.catalog.put( "P2", new BulkProduct("P2", "USB-C Cable", 120.0, 5, 10) );
        this.catalog.put( "P3", new FragileProduct("P3", "Glass Vase", 480.0, 30.0) );
        this.catalog.put( "P4", new BulkProduct("P4", "Notebook A5", 45.0, 10, 15.0) );
        this.catalog.put( "P5", new RegularProduct("P5", "Desk Lamp", 900.0) );
        this.catalog.put( "P6", new FragileProduct("P6", "Ceramic Mug Set", 260.0, 20.0) );

        this.orders = new LinkedHashMap<>();

        this.nextOrderNumber = INITIAL_ORDER_NUMBER;
    }

    public List<Product> getCatalog() {
        return List.copyOf(this.catalog.values());
    }

    public Product findProduct(String productId) {
        if ( CommonArgsChecks.isInvalidStringArg(productId) ) {
            throw new IllegalArgumentException( "Invalid Product ID entered!! Product ID must not be null nor blank" );
        }

        Product productFound = this.catalog.get(productId.trim().toUpperCase());
        if ( productFound == null ) {
            throw new IllegalArgumentException( "Product not found: " + productId );
        }
        return productFound;
    }

    public Order createOrder(String customerName) {
        String newOrderId = ORDER_ID_PREFIX + this.nextOrderNumber;
        Order newOrder = new Order(newOrderId, customerName);
        this.orders.put(newOrderId, newOrder);
        this.nextOrderNumber++;
        return newOrder;
    }

    public Order findOrder (String orderId) {
        if ( CommonArgsChecks.isInvalidStringArg(orderId) ) {
            throw new IllegalArgumentException( "Invalid Order ID Entered!!" );
        }

        orderId = orderId.trim().toUpperCase();
        if ( !orderId.startsWith(ORDER_ID_PREFIX) ) {
            throw new IllegalArgumentException( "Invalid Order ID Entered!! Must start with " + ORDER_ID_PREFIX );
        }
        Order foundOrder = this.orders.get(orderId);
        if ( foundOrder == null ) {
            throw new IllegalArgumentException( "Order not found: " + orderId );
        }

        return foundOrder;
    }

    public List<Order> getAllOrders() {
        return List.copyOf(orders.values());
    }
}
