class SignalController {

    private String currentSignal = "RED";
    private int redCount = 0;
    private final int totalCycles = 3;

    public synchronized void showSignal(String signal) {

        try {
            // Wait until it is this signal's turn
            while (!currentSignal.equals(signal)
                    && !(signal.equals("RED")
                    && redCount >= totalCycles)) {
                wait();
            }

            // Stop after completing all cycles
            if (signal.equals("RED")
                    && redCount >= totalCycles) {
                notifyAll();
                return;
            }

            System.out.println(signal + " signal is ON");

            switch (signal) {
                case "RED":
                    currentSignal = "GREEN";
                    break;

                case "GREEN":
                    currentSignal = "YELLOW";
                    break;

                case "YELLOW":
                    currentSignal = "RED";
                    redCount++;
                    break;
            }

            Thread.sleep(1000);

            notifyAll();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            notifyAll();
        }
    }

    public synchronized boolean isFinished() {
        return redCount >= totalCycles;
    }
}

class SignalThread extends Thread {

    private SignalController controller;
    private String signal;

    SignalThread(SignalController controller, String signal) {
        this.controller = controller;
        this.signal = signal;
    }

    public void run() {
        while (!Thread.currentThread().isInterrupted()) {

            synchronized (controller) {
                if (signal.equals("RED")
                        && controllerFinished()) {
                    break;
                }
            }

            controller.showSignal(signal);

            synchronized (controller) {
                if (signal.equals("RED")
                        && controllerFinished()) {
                    break;
                }
            }
        }
    }

    private boolean controllerFinished() {
        return controller.isFinished();
    }
}

public class TrafficSignalController {
    public static void main(String[] args) {

        SignalController controller = new SignalController();

        SignalThread red = new SignalThread(controller, "RED");
        SignalThread green = new SignalThread(controller, "GREEN");
        SignalThread yellow = new SignalThread(controller, "YELLOW");

        red.start();
        green.start();
        yellow.start();

        try {
            red.join();
            green.join();
            yellow.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("\nTraffic Signal Simulation Completed.");
    }
}