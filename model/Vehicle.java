package model;

import enums.VehicleType;

public class Vehicle {
    private final String vehicleId;
    private final String registrationNumber;
    private final String model;
    private final VehicleType vehicleType;

    public Vehicle (String vehicleId, String registrationNumber, String model, VehicleType vehicleType) {
        if (vehicleId == null || vehicleId.isBlank()) {
            throw new IllegalArgumentException("Vehicle id cannot be null or blank!");

        }
        if (registrationNumber == null || registrationNumber.isBlank()) {
            throw new IllegalArgumentException("Registration number id cannot be null or blank!");

        }
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model cannot be null or blank!");

        }
        this.vehicleId = vehicleId;
        this.registrationNumber = registrationNumber;
        this.model = model;
        this.vehicleType = vehicleType;

    }

    public String getModel() {return model; }
    public VehicleType getVehicleType() {return vehicleType; }


}
