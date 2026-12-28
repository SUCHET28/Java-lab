package smarthome;

public class Fan implements Switchable {

    @Override
    public void turnOn() {
        System.out.println("Fan is turned ON");
    }

    @Override
    public void turnOff() {
        System.out.println("Fan is turned OFF");
    }
}