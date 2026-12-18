package model;


import enums.DriverStatus;

public class Driver extends User {
    private final String licenseNumber;
    private DriverStatus driverStatus;
    private Location currentLocation;
    private Vehicle vehicle;

    public Driver(String userId, String name, String emailId, String phoneNumber, String passwordHash,String licenseNumber, Location currentLocation, Vehicle vehicle ) {
        super(userId, name, emailId, phoneNumber, passwordHash);

        if (licenseNumber == null || licenseNumber.isBlank()) {
            throw new IllegalArgumentException("License Number id mandatory!");
        }
        if (currentLocation == null) {
            throw new IllegalArgumentException("Current location is required!");
        }

        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle is required!");
        }

        this.licenseNumber = licenseNumber;
        this.driverStatus = DriverStatus.OFFLINE;
        this.currentLocation = currentLocation;
        this.vehicle = vehicle;
    
    }

    public String getLicenseNumber() {return licenseNumber; }
    public DriverStatus getDriverStatus() {return driverStatus; }
    public Location getCurrentLocation() {return currentLocation; }
    public Vehicle getVehicle() {return vehicle; } 

    public void goOnline() {
        if (driverStatus != DriverStatus.OFFLINE) {
            throw new IllegalStateException("Driver Should be OFFLINE!");

        }

        driverStatus = DriverStatus.AVAILABLE;

    }

    public void goOffline() {
        if (driverStatus != DriverStatus.AVAILABLE) {
            throw new IllegalStateException("Driver must be AVAILABLE before going OFFLINE!");
        }
        driverStatus = DriverStatus.OFFLINE;
    }

    public void markBusy() {
        if (driverStatus != DriverStatus.AVAILABLE) {
            throw new IllegalStateException("Driver must be AVAILABLE before getting Busy!");
        }
        driverStatus = DriverStatus.BUSY;
        
    }

    public void markAvailable() {
            if (driverStatus != DriverStatus.BUSY) {
                throw new IllegalStateException("Driver Should be busy");
            }
            driverStatus = DriverStatus.AVAILABLE;

        
    }

    public void updateLocation(Location location) {
        if (location == null) {
            throw new IllegalArgumentException("Location cannot be null!");
        }

        this.currentLocation = location;

    }

    public synchronized boolean assignRide() {
        if (driverStatus != DriverStatus.AVAILABLE) {
            return false;
        }
        driverStatus = DriverStatus.BUSY;

        return true;
    }


    
}
