package service;

import java.util.UUID;
import model.Location;
import model.Ride;
import model.Rider;
import repository.RideRepository;

public class RideService {
    private final RideRepository rideRepository;

    public RideService(RideRepository rideRepository) {
        this.rideRepository = rideRepository;
    }

    public Ride requestRide(Rider rider, Location pickupLocation, Location dropLocation) {
        String rideId = UUID.randomUUID().toString();
        Ride ride = new Ride(rideId, rider, pickupLocation, dropLocation);

        rideRepository.save(ride);

        return ride;
        


    }
    
    

}
