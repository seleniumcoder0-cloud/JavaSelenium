package c;

interface GPS {
    default void start() {
        System.out.println("GPS is starting...");
    }
}

interface Bluetooth {
    default void start() {
        System.out.println("Bluetooth is starting...");
    }
}

class SystemController implements GPS, Bluetooth {
    // Conflict resolution is MANDATORY
    @Override
    public void start() {
        // You can choose to call one specific interface's method
        GPS.super.start();
        System.out.println("System Controller has resolved the conflict.");
        Bluetooth.super.start();
        System.out.println("Bluetooth System Controller has resolved the conflict.");
    }
}