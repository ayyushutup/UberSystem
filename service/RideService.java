package service;

import enums.DriverStatus;
import java.util.Optional;
import java.util.UUID;
import model.Driver;
import model.Location;
import model.Ride;
import model.Rider;
import repository.RideRepository;


public class RideService {
    private final RideRepository rideRepository;
    private final DriverMatchingService driverMatchingService;

    public RideService(RideRepository rideRepository, DriverMatchingService driverMatchingService) {
        this.rideRepository = rideRepository;
        this.driverMatchingService = driverMatchingService;
    }

    public Ride requestRide(Rider rider, Location pickupLocation, Location dropLocation) {
        String rideId = UUID.randomUUID().toString();
        Ride ride = new Ride(rideId, rider, pickupLocation, dropLocation);

        rideRepository.save(ride);

        Optional<Driver> nearestDriver = driverMatchingService.findNearestDriver(pickupLocation);

        nearestDriver.ifPresent(driver -> {
            ride.assignDriver(driver);
            driver.setDriverStatus(DriverStatus.BUSY);

        });

        

        return ride;

        
        


    }
    
    

}
