package repository;

import model.Ride;
import java.util.List;
import java.util.Optional;

public interface RideRepository {
    void save(Ride ride);

    Optional<Ride> findById(String rideId);

    List<Ride> finalAll();


    
}
