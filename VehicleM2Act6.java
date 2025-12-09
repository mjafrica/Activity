package ph.com.bpi.hello;

public abstract class VehicleM2Act6 {
    int numberOfWheels;
    String brand;

    public VehicleM2Act6(int numberOfWheels, String brand) {
        this.numberOfWheels = numberOfWheels;
        this.brand = brand;
    }

    public abstract void startEngine();

    public void destroy() {
        System.out.println("Destroying "+ brand);
    }
}
