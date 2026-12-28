package smarthome;

public class Main {

    public static void main(String[] args) {

        // Interface references holding different device objects
        Switchable device;

        device = new Light();
        device.turnOn();
        device.turnOff();

        System.out.println();

        device = new Fan();
        device.turnOn();
        device.turnOff();

        System.out.println();

        device = new AirConditioner();
        device.turnOn();
        device.turnOff();
    }
}