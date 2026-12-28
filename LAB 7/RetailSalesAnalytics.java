import java.util.*;
import java.util.stream.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

class Sale {
    String product;
    int quantity;
    double amount;
    LocalDate date;

    Sale(String product, int quantity, double amount, String date) {
        this.product = product;
        this.quantity = quantity;
        this.amount = amount;
        this.date = LocalDate.parse(date);
    }
}

public class RetailSalesAnalytics {
    public static void main(String[] args) {

        List<Sale> sales = Arrays.asList(
            new Sale("Laptop", 2, 100000, "2026-01-10"),
            new Sale("Mobile", 5, 75000, "2026-01-15"),
            new Sale("Headphones", 10, 20000, "2026-02-05"),
            new Sale("Laptop", 1, 50000, "2026-02-12"),
            new Sale("Mobile", 3, 45000, "2026-02-20"),
            new Sale("Keyboard", 8, 16000, "2026-03-08")
        );

        // Calculate monthly revenue
        Map<YearMonth, Double> monthlyRevenue = sales.stream()
            .collect(Collectors.groupingBy(
                s -> YearMonth.from(s.date),
                TreeMap::new,
                Collectors.summingDouble(s -> s.amount)
            ));

        System.out.println("Monthly Revenue:");
        monthlyRevenue.forEach((month, revenue) ->
            System.out.printf("%s : Rs. %.2f%n", month, revenue)
        );

        // Find the top-selling product by total quantity
        Map<String, Integer> productQuantity = sales.stream()
            .collect(Collectors.groupingBy(
                s -> s.product,
                Collectors.summingInt(s -> s.quantity)
            ));

        Map.Entry<String, Integer> topProduct = productQuantity.entrySet()
            .stream()
            .max(Map.Entry.comparingByValue())
            .orElse(null);

        System.out.println("\nTop Selling Product:");
        if (topProduct != null) {
            System.out.println(topProduct.getKey()
                + " - " + topProduct.getValue() + " units");
        }

        // Filter transactions above a user-defined amount
        Scanner sc = new Scanner(System.in);

        System.out.print("\nEnter minimum transaction amount: Rs. ");
        double limit = sc.nextDouble();

        System.out.println("\nTransactions Above Rs. " + limit + ":");

        sales.stream()
            .filter(s -> s.amount > limit)
            .forEach(s -> System.out.printf(
                "%s | %s | Rs. %.2f%n",
                s.product, s.date, s.amount
            ));

        sc.close();
    }
}