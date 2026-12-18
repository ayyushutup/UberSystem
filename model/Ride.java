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
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    private LocalDateTime cancelledAt;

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

    public Ride(
    String rideId,
    Rider rider,
    Driver driver,
    Location pickupLocation,
    Location dropLocation,
    RideStatus status,
    LocalDateTime requestedAt
) {
    this.rideId = rideId;
    this.rider = rider;
    this.driver = driver;
    this.pickupLocation = pickupLocation;
    this.dropLocation = dropLocation;
    this.status = status;
    this.requestedAt = requestedAt;
}

    public String getRideId() {return rideId; }
    public Rider getRider() {return rider; }
    public Driver getDriver() {return driver; }
    public Location getPickupLocation() {return pickupLocation; }
    public Location getDropLocation() {return dropLocation; }
    public RideStatus getStatus() {return status; }
    public LocalDateTime getRequestedAt() {return requestedAt; } 
    public LocalDateTime getStartedAt() {return startedAt; }
    public LocalDateTime getCompletedAt() {return completedAt; }
    public LocalDateTime getCancelledAt() {return cancelledAt; }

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

    public void acceptRide() {
        if (driver == null) {
            throw new IllegalStateException("No driver assigned to this ride!");
        }

        if (status != RideStatus.DRIVER_ASSIGNED) {
            throw new IllegalStateException("Driver is not been Assigned Yet!");
        }

        status = RideStatus.DRIVER_ACCEPTED;
    }

    public void driverArrived() {
        if (status != RideStatus.DRIVER_ACCEPTED) {
            throw new IllegalStateException("Driver must be Accepted!");
        }

        status = RideStatus.DRIVER_ARRIVED;
    }

    public void startRide() {
        if (status != RideStatus.DRIVER_ARRIVED) {
            throw new IllegalStateException("Driver must have ARRIVED at the location!");
        }
        
        this.startedAt = LocalDateTime.now();
        status = RideStatus.IN_PROGRESS;
        

    }

    public void completeRide() {
        if (status != RideStatus.IN_PROGRESS) {
            throw new IllegalStateException("Ride must be IN PROGRESS!");
        }
        
        this.completedAt = LocalDateTime.now();
        status = RideStatus.COMPLETED;
        


    }

    public void cancelRide() {
        if (status != RideStatus.REQUESTED && status != RideStatus.DRIVER_ASSIGNED) {
            throw new IllegalStateException("Cancellation can only happy during REQEST OR ASSIGNED!");
        }
        
        this.cancelledAt = LocalDateTime.now();
        status = RideStatus.CANCELLED;
    }


    
}
