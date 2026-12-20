package com.example.cardealershipapi.repositories;

import com.example.cardealershipapi.entities.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    // SELECT * FROM vehicles WHERE column LIKE '%make, model, vehicleType, etc...%';
    // TODO: Finish these then figure out number searchs (see opencode chat)
    List<Vehicle> findByMakeContainingIgnoreCase(String make);
    List<Vehicle> findByModelContainingIgnoreCase(String model);
    List<Vehicle> findByColorContainingIgnoreCase(String color);
    List<Vehicle> findByVehicleTypeContainingIgnoreCase(String type);
    Optional<Vehicle> findByVinContainingIgnoreCase(String vin);

    List<Vehicle> findBySalePriceGreaterThanEqual(BigDecimal minPrice);
    List<Vehicle> findBySalePriceLessThanEqual(BigDecimal maxPrice);
    List<Vehicle> findByYearGreaterThanEqual(int minYear);
    List<Vehicle> findByYearLessThanEqual(int maxYear);
    List<Vehicle> findByOdometerLessThanEqual(int minMiles);
    List<Vehicle> findByOdometerGreaterThanEqual(int maxMiles);
}
