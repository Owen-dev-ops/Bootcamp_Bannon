package com.example.cardealershipapi.services;

import com.example.cardealershipapi.entities.Vehicle;
import com.example.cardealershipapi.repositories.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {
    @Autowired
    VehicleRepository vehicleRepository;

    /* SEARCH */
    public List<Vehicle> getAllVehicles(){
        List<Vehicle> vehicles = vehicleRepository.findAll();
        return vehicles;
    }

    public List<Vehicle> searchVehiclesByMake(String make){
        return vehicleRepository.findByMakeContainingIgnoreCase(make);
    }

    public List<Vehicle> searchVehiclesByModel(String model){
        return vehicleRepository.findByModelContainingIgnoreCase(model);
    }

    public List<Vehicle> searchVehiclesByColor(String color){
        return vehicleRepository.findByColorContainingIgnoreCase(color);
    }

    public List<Vehicle> searchVehiclesByType(String type){
        return vehicleRepository.findByVehicleTypeContainingIgnoreCase(type);
    }

    public List<Vehicle> searchVehiclesByMinPrice(BigDecimal minPrice){
        return vehicleRepository.findBySalePriceGreaterThanEqual(minPrice);
    }

    public List<Vehicle> searchVehiclesByMaxPrice(BigDecimal maxPrice){
        return vehicleRepository.findBySalePriceLessThanEqual(maxPrice);
    }

    public List<Vehicle> searchVehiclesByMinYear(int minYear){
        return vehicleRepository.findByYearGreaterThanEqual(minYear);
    }

    public List<Vehicle> searchVehiclesByMaxYear(int maxYear){
        return vehicleRepository.findByYearLessThanEqual(maxYear);
    }

    public List<Vehicle> searchVehiclesByMinMileage(int minMiles){
        return vehicleRepository.findByOdometerGreaterThanEqual(minMiles);
    }

    public List<Vehicle> searchVehiclesByMaxMileage(int maxMiles){
        return vehicleRepository.findByOdometerLessThanEqual(maxMiles);
    }

    public Optional<Vehicle> searchVehiclesByVin(String vin){
        return vehicleRepository.findByVinContainingIgnoreCase(vin);
    }

    /* POST */
    public Vehicle create(Vehicle vehicle){
        Vehicle newVehicle = vehicleRepository.save(vehicle);

        return newVehicle;
    }

    /* DELETE */
    public boolean delete(String vin){
        Optional<Vehicle> vehicleToDelete = vehicleRepository.findByVinContainingIgnoreCase(vin);

        if (vehicleToDelete.isPresent()) {
            vehicleRepository.delete(vehicleToDelete.get());
            return true;
        }
        return false;
    }

    /* PUT */
    public Vehicle update(String vin, Vehicle vehicle){
        Optional<Vehicle> updatedVehicle = vehicleRepository.findByVinContainingIgnoreCase(vin);

        if(updatedVehicle.isEmpty()){
            return null;
        }

        Vehicle vehicleToUpdate = updatedVehicle.get();

        if(vehicle.getDealershipId() != null) vehicleToUpdate.setDealershipId(vehicle.getDealershipId());
        if(vehicle.getColor() != null)vehicleToUpdate.setColor(vehicle.getColor());
        if(vehicle.getOdometer() != null)vehicleToUpdate.setOdometer(vehicle.getOdometer());
        if(vehicle.getSalePrice() != null)vehicleToUpdate.setSalePrice(vehicle.getSalePrice());
        if(vehicle.getIsSold() != null)vehicleToUpdate.setIsSold(vehicle.getIsSold());

        vehicleRepository.save(vehicleToUpdate);
        return vehicleToUpdate;
    }

}
