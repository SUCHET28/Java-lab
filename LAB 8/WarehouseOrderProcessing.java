import java.util.concurrent.*;

class Order {
    int orderId;
    int quantity;
    boolean accepted;

    Order(int orderId, int quantity) {
        this.orderId = orderId;
        this.quantity = quantity;
    }
}

public class WarehouseOrderProcessing {

    static final Order STOP = new Order(-1, 0);

    static BlockingQueue<Order> orderQueue =
            new LinkedBlockingQueue<>();

    static BlockingQueue<Order> dispatchQueue =
            new LinkedBlockingQueue<>();

    static int stock = 20;

    public static void main(String[] args) throws InterruptedException {

        // Thread 1: Order placement
        Thread placementThread = new Thread(() -> {
            try {
                int[] quantities = {5, 8, 10, 3};

                for (int i = 0; i < quantities.length; i++) {
                    Order order = new Order(i + 1, quantities[i]);

                    System.out.println("Order placed: "
                            + order.orderId
                            + " | Quantity: " + order.quantity);

                    orderQueue.put(order);
                }

                orderQueue.put(STOP);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Thread 2: Inventory update
        Thread inventoryThread = new Thread(() -> {
            try {
                while (true) {
                    Order order = orderQueue.take();

                    if (order.orderId == -1) {
                        dispatchQueue.put(STOP);
                        break;
                    }

                    synchronized (WarehouseOrderProcessing.class) {
                        if (stock >= order.quantity) {
                            stock -= order.quantity;
                            order.accepted = true;

                            System.out.println(
                                "Inventory updated for Order "
                                + order.orderId
                                + " | Remaining Stock: " + stock
                            );
                        } else {
                            order.accepted = false;

                            System.out.println(
                                "Insufficient stock for Order "
                                + order.orderId
                            );
                        }
                    }

                    dispatchQueue.put(order);
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Thread 3: Dispatch
        Thread dispatchThread = new Thread(() -> {
            try {
                while (true) {
                    Order order = dispatchQueue.take();

                    if (order.orderId == -1) {
                        break;
                    }

                    if (order.accepted) {
                        System.out.println(
                            "Order " + order.orderId
                            + " dispatched successfully."
                        );
                    } else {
                        System.out.println(
                            "Order " + order.orderId
                            + " not dispatched."
                        );
                    }
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        placementThread.start();
        inventoryThread.start();
        dispatchThread.start();

        placementThread.join();
        inventoryThread.join();
        dispatchThread.join();

        System.out.println("\nWarehouse Processing Completed.");
        System.out.println("Final Stock: " + stock);
    }
}