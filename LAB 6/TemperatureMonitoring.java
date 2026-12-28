import java.util.*;
import java.util.function.*;

public class TemperatureMonitoring {
    public static void main(String[] args) {

        List<Double> temperatures =
                Arrays.asList(28.5, 32.0, 36.5, 40.0, 30.5, 38.0);

        // Function converts Celsius to Fahrenheit
        Function<Double, Double> convert =
                c -> (c * 9 / 5) + 32;

        // Predicate checks whether temperature exceeds 35 Celsius
        Predicate<Double> highTemperature =
                c -> c > 35.0;

        // Function formats the alert message
        Function<Double, String> formatAlert =
                c -> String.format(
                        "WARNING: High temperature %.1f C (%.1f F)",
                        c, convert.apply(c));

        System.out.println("Temperature Readings:");
        temperatures.forEach(t ->
                System.out.printf("%.1f C = %.1f F%n",
                        t, convert.apply(t)));

        System.out.println("\nHigh Temperature Alerts:");

        temperatures.stream()
                .filter(highTemperature)
                .map(formatAlert)
                .forEach(System.out::println);

        System.out.println("\nMonitoring Completed.");
    }
}