public class Phone extends Device {
    private String brand;

    public Phone(String brand, int batteryLevel) {
        super(brand, batteryLevel);
        this.brand = brand;
    }

    @Override
    public void powerSaveing() {
        System.out.println(brand + ": Screen brightness lowered");
    }

}
