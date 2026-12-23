
public class Main {
    public static void main(String[] args) {
        Device[] devices = {
                new Phone("Sam", 80),
                new Laptop("LOQ", 30),
                new Phone("Apple", 95)
        };

        for (Device device : devices) {
            try {
                device.charge(15);
            } catch (overChargeException e) {
                System.out.println(e.getMessage());
            } finally {
                device.showBattery();
            }

            device.powerSaveing();

            if (device instanceof Laptop) {
                Laptop laptop = (Laptop) device;
                laptop.connectProjector();
            }
        }
    }
}
