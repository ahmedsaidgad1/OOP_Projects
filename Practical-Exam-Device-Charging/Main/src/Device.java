public abstract class Device implements Chargeable {
    private String brand;
    protected int batteryLevel;

    public Device(String brand, int batteryLevel) {
        this.brand = brand;
        this.batteryLevel = batteryLevel;
    }

    @Override
    public int getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    public void showBattery() {
        System.out.println("Battery level: " + batteryLevel + "%");
    }

    @Override
    public void charge(int amount) throws OverChargeException {
        if (batteryLevel + amount > MAX_BATTERY) {
            throw new OverChargeException("Cannot charge " + brand + " by " + amount + "%, battery would exceed 100%");
        }
        batteryLevel += amount;
        System.out.println("Charging " + brand + " by " + amount + "%");
    }

    @Override
    public void powerSaveing() {
    }
}
