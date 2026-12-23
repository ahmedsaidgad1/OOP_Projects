
public class Laptop extends Device {
    private String brand;

    public Laptop(String brand, int batteryLevel) {
        super(brand, batteryLevel);
        this.brand = brand;
    }

    @Override
    public void powerSaveing() {
        System.out.println(brand + ": CPU speed reduced");
    }

    public void connectProjector() {
        System.out.println(brand + ": Connected to projector");
    }

}
