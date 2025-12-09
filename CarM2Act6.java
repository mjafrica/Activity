package ph.com.bpi.hello;

public class CarM2Act6 extends VehicleM2Act6 implements RefuelableM2Act6 {

    public CarM2Act6(int numberOfWheels, String brand) {
        super(numberOfWheels, brand);

    }

    public void startEngine() {
        System.out.println("Starting " + brand + " Car engine" );
    }

    public void refuel() {
        System.out.println("Refueling " + brand + " Car");
    }
}
