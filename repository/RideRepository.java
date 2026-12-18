package repository;

import java.util.List;
import java.util.Optional;
import model.Ride;

public interface RideRepository {
    void save(Ride ride);

    Optional<Ride> findById(String rideId);

    List<Ride> findAll();


    
}
