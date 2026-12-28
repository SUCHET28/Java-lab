package smarthome;

public class AirConditioner implements Switchable {

    @Override
    public void turnOn() {
        System.out.println("Air Conditioner is turned ON");
    }

    @Override
    public void turnOff() {
        System.out.println("Air Conditioner is turned OFF");
    }
}