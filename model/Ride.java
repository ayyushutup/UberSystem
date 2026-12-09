package model;



import enums.RideStatus;
import java.time.LocalDateTime;

public class Ride {
    private final String rideId;
    private final Rider rider;
    private Driver driver;
    private final Location pickupLocation;
    private final Location dropLocation;
    private RideStatus status;
    private final LocalDateTime requestedAt;

    public Ride(String rideId, Rider rider, Location pickupLocation, Location dropLocation) {
        if (rider == null) {
            throw new IllegalArgumentException("Rider cannot be null");
        }
        if (rideId == null || rideId.isBlank()) {
            throw new IllegalArgumentException("Ride ID cannot be null");
        }
        if (pickupLocation == null) {
            throw new IllegalArgumentException("Pick Up cannot be null");
        }
        if (dropLocation == null) {
            throw new IllegalArgumentException("Drop location cannot be null");
        }
        this.rideId = rideId;
        this.rider = rider;
        this.status = RideStatus.REQUESTED;
        this.pickupLocation = pickupLocation;
        this.dropLocation = dropLocation;
        this.requestedAt = LocalDateTime.now();
    }

    public String getRideId() {return rideId; }
    public Rider getRider() {return rider; }
    public Driver getDriver() {return driver; }
    public Location getPickupLocation() {return pickupLocation; }
    public Location getDropLocation() {return dropLocation; }
    public RideStatus getStatus() {return status; }
    public LocalDateTime getRequestedAt() {return requestedAt; } 

    public void assignDriver(Driver driver) {
        if (driver == null) {
            throw new IllegalArgumentException("Driver cannot be null!");
        }
        if (status != RideStatus.REQUESTED) {
            throw new IllegalStateException("Status should be REQUESTED");

        }
        
        this.driver = driver;
        status = RideStatus.DRIVER_ASSIGNED;

    }


    
}
