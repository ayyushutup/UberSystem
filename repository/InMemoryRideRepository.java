package repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.Optional;

import model.Ride;

public class InMemoryRideRepository implements RideRepository {
    private final Map<String, Ride> rides = new HashMap<>();

    @Override
    public void save(Ride ride) {
        if (ride == null) {
            throw new IllegalArgumentException("Ride cannot be rull!");
        }

        rides.put(ride.getRideId(), ride);
    }

    @Override
    public Optional<Ride> findById(String rideId) {
        if (rideId == null || rideId.isBlank()) {
            throw new IllegalArgumentException("Ride ID caanot be null!");
        }

        return Optional.ofNullable(rides.get(rideId));

    }

    @Override
    public List<Ride> findAll() {
        return new ArrayList<>(rides.values());


    }

    


    
}
