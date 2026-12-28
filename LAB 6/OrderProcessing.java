import java.util.*;
import java.util.function.*;

class Order {
    int orderId;
    String status;
    double amount;

    Order(int orderId, String status, double amount) {
        this.orderId = orderId;
        this.status = status;
        this.amount = amount;
    }

    void display() {
        System.out.printf("Order ID: %d | Status: %s | Amount: Rs. %.2f%n",
                orderId, status, amount);
    }
}

public class OrderProcessing {
    public static void main(String[] args) {

        List<Order> orders = new ArrayList<>();

        orders.add(new Order(101, "CONFIRMED", 2500));
        orders.add(new Order(102, "PENDING", 800));
        orders.add(new Order(103, "CONFIRMED", 5000));
        orders.add(new Order(104, "CANCELLED", 1200));
        orders.add(new Order(105, "CONFIRMED", 1500));

        // Sort orders by amount in ascending order
        orders.sort((o1, o2) ->
                Double.compare(o1.amount, o2.amount));

        System.out.println("Orders Sorted by Amount:");
        orders.forEach(o -> o.display());

        // Predicate filters confirmed orders
        Predicate<Order> confirmed =
                o -> o.status.equalsIgnoreCase("CONFIRMED");

        System.out.println("\nConfirmed Orders:");
        orders.stream()
              .filter(confirmed)
              .forEach(o -> o.display());

        // Function applies 10% discount to orders >= Rs. 2000
        Function<Order, Double> discount =
                o -> o.amount >= 2000
                     ? o.amount * 0.90
                     : o.amount;

        System.out.println("\nOrders After Discount:");
        orders.stream()
              .filter(confirmed)
              .forEach(o -> System.out.printf(
                      "Order ID: %d | Original: Rs. %.2f | Final: Rs. %.2f%n",
                      o.orderId, o.amount, discount.apply(o)));
    }
}