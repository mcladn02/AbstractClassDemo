package io.github.mcladn02.dmvinfo.passenger;
import io.github.mcladn02.dmvinfo.Vehicle;
import io.github.mcladn02.dmvinfo.VehicleTypes;

public abstract class PassengerVehicle extends Vehicle {
    private final Makes make;

    public PassengerVehicle(String vin, int manufactureYear, Makes make) {
        super(vin, manufactureYear, VehicleTypes.PASSENGER);
        this.make = make;
    }
}
