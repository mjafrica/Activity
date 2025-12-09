package ph.com.bpi.hello;

public class MyApplicationM2Act6 {

    public static void main(String[] args) {
    	CarM2Act6 myCar = new CarM2Act6(4, "BYD");
        TruckM2Act6 myTruck = new TruckM2Act6(6, "VOLVO");

        myCar.startEngine();
        myCar.refuel();

        myTruck.startEngine();
        myTruck.refuel();

        destroyVehicle(myCar);
        destroyVehicle(myTruck);
    }

    public static void destroyVehicle(VehicleM2Act6 vehicle) {
        vehicle.destroy();
    }
}
