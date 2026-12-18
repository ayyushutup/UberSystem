
package repository;

import model.Ride;
import config.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

public class MySQLRideRepository implements RideRepository {

    @Override
    public void save(Ride ride) {

        String sql = "INSERT INTO rides (ride_id, rider_id, driver_id, " +
                "pickup_latitude, pickup_longitude, drop_latitude, " +
                "drop_longitude, status, requested_at) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, ride.getRideId());
            statement.setString(2, ride.getRider().getUserId());

            if (ride.getDriver() != null) {
                statement.setString(3, ride.getDriver().getUserId());
            } else {
                statement.setNull(3, java.sql.Types.VARCHAR);
            }

            statement.setDouble(4, ride.getPickupLocation().getLatitude());
            statement.setDouble(5, ride.getPickupLocation().getLongitude());
            statement.setDouble(6, ride.getDropLocation().getLatitude());
            statement.setDouble(7, ride.getDropLocation().getLongitude());

            statement.setString(8, ride.getStatus().name());

            statement.setTimestamp(
                    9, Timestamp.valueOf(ride.getRequestedAt())
            );

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Failed to save ride", e);
        }
    }

    @Override
    public Optional<Ride> findById(String rideId) {
        throw new UnsupportedOperationException(
                "Ride retrieval is not implemented yet"
        );
    }

    @Override
    public List<Ride> findAll() {
        throw new UnsupportedOperationException(
                "Ride retrieval is not implemented yet"
        );
    }
}
