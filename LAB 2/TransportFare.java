class Ticket {

    double calculateFare(double distance) {
        return distance * 5;
    }

    // Overloaded method
    double calculateFare(String zone) {
        return 0;
    }
}

class Bus extends Ticket {

    @Override
    double calculateFare(double distance) {
        return distance * 2;
    }

    @Override
    double calculateFare(String zone) {
        return zone.equalsIgnoreCase("A") ? 15 : 25;
    }
}

class Metro extends Ticket {

    @Override
    double calculateFare(double distance) {
        return distance * 3;
    }

    @Override
    double calculateFare(String zone) {
        return zone.equalsIgnoreCase("A") ? 20 : 40;
    }
}

class Cab extends Ticket {

    @Override
    double calculateFare(double distance) {
        return 50 + distance * 12;
    }

    @Override
    double calculateFare(String zone) {
        return zone.equalsIgnoreCase("A") ? 100 : 200;
    }
}

public class TransportFare {

    public static void main(String[] args) {

        Ticket bus = new Bus();
        Ticket metro = new Metro();
        Ticket cab = new Cab();

        double distance = 10;
        String zone = "A";

        System.out.println("TRANSPORT FARE CALCULATOR");

        System.out.println("\nDistance: " + distance + " km");

        System.out.println("Bus Fare: Rs. "
                           + bus.calculateFare(distance));

        System.out.println("Metro Fare: Rs. "
                           + metro.calculateFare(distance));

        System.out.println("Cab Fare: Rs. "
                           + cab.calculateFare(distance));

        System.out.println("\nZone: " + zone);

        System.out.println("Bus Zone Fare: Rs. "
                           + bus.calculateFare(zone));

        System.out.println("Metro Zone Fare: Rs. "
                           + metro.calculateFare(zone));

        System.out.println("Cab Zone Fare: Rs. "
                           + cab.calculateFare(zone));
    }
}