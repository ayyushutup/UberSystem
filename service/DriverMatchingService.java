
package service;

import enums.DriverStatus;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import model.Driver;
import model.Location;

public class DriverMatchingService {

    private final List<Driver> drivers;

    public DriverMatchingService(List<Driver> drivers) {
        this.drivers = Objects.requireNonNull(drivers);
    }

    public Optional<Driver> findNearestDriver(Location pickupLocation) {

        Driver nearestDriver = null;
        double minDistance = Double.MAX_VALUE;

        for (Driver driver : drivers) {

            if (driver.getDriverStatus() == DriverStatus.AVAILABLE) {

                Location driverLocation = driver.getCurrentLocation();

                if (driverLocation == null) {
                    continue;
                }

                double distance = DistanceCalculator.calculateDistance(
                    driverLocation,
                    pickupLocation
                );

                if (distance < minDistance) {
                    minDistance = distance;
                    nearestDriver = driver;
                }
            }
        }

        return Optional.ofNullable(nearestDriver);
    }
}
