package service;

import java.util.Objects;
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
        this.rideRepository = Objects.requireNonNull(rideRepository);
        this.driverMatchingService = Objects.requireNonNull(driverMatchingService);
    }

    public Ride requestRide(Rider rider, Location pickupLocation, Location dropLocation) {
        String rideId = UUID.randomUUID().toString();
        Ride ride = new Ride(rideId, rider, pickupLocation, dropLocation);

        rideRepository.save(ride);

        Optional<Driver> nearestDriver = driverMatchingService.findNearestDriver(pickupLocation);

        nearestDriver.ifPresent(driver -> {
            boolean assigned = driver.assignRide();

            if(assigned) {
                ride.assignDriver(driver);

            }

        });

        

        return ride;

        
        


    }
    
    

}
