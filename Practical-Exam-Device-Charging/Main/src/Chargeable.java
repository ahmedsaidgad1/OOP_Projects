public interface Chargeable {
    final int MAX_BATTERY = 100;

    int getBatteryLevel();

    void charge(int amount) throws OverChargeException;

    void powerSaveing();

    default void showBattery() {
        System.out.println("Battery: " + getBatteryLevel());
    }
}
