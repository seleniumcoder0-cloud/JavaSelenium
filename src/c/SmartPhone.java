package c;

import java.io.Serializable;

// 1. Interface (Capability)
interface Camera {
    void takePhoto(); // Abstract by default
}

interface MusicPlayer {
    void playMusic();
}

// 2. Abstract Class (Identity)
abstract class ElectronicDevice {
    ElectronicDevice() {
        System.out.println("Electronic Device initialized.");
    }

    abstract void powerSource(); // Abstract method

    void basicFunction() { // Non-abstract method
        System.out.println("This device can be turned ON/OFF.");
    }
}

// 3. Child Class implementing Multiple Inheritance
class SmartPhone extends ElectronicDevice implements Camera, MusicPlayer {

    @Override
    void powerSource() {
        System.out.println("Power Source: Lithium-ion Battery.");
    }

    @Override
    public void takePhoto() {
        System.out.println("Taking a 4K resolution photo...");
    }

    @Override
    public void playMusic() {
        System.out.println("Playing music via Spotify...");
    }
}
