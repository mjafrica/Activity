package ph.com.bpi.hello;

public class TruckM2Act6 extends VehicleM2Act6 implements RefuelableM2Act6 {

    public TruckM2Act6(int numberOfWheels, String brand) {
        super(numberOfWheels, brand);
    }

    public void startEngine() {
        System.out.println("Starting " + brand + " Truck engine");
    }

    public void refuel() {
        System.out.println("Refueling " + brand + " Truck");
    }
}
