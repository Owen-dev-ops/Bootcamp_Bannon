package com.example.cardealershipapi.controllers;

import com.example.cardealershipapi.entities.Vehicle;
import com.example.cardealershipapi.services.VehicleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {
    @Autowired
    private VehicleService vehicleService;


    /* Get */
    @GetMapping
    public ResponseEntity<List<Vehicle>> getAllVehicles(){
        List<Vehicle> vehicles = vehicleService.getAllVehicles();
        return new ResponseEntity<>(vehicles, HttpStatus.OK);
    }

    @GetMapping("/search/make")
    public ResponseEntity<List<Vehicle>> searchVehiclesByMake(@RequestParam String make){
        List<Vehicle> vehicles = vehicleService.searchVehiclesByMake(make);
        if(!vehicles.isEmpty()){
            return new ResponseEntity<>(vehicles, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    @GetMapping("/search/model")
    public ResponseEntity<List<Vehicle>> searchVehiclesByModel(@RequestParam String model){
        List<Vehicle> vehicles = vehicleService.searchVehiclesByModel(model);
        if(!vehicles.isEmpty()){
            return new ResponseEntity<>(vehicles, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    @GetMapping("/search/color")
    public ResponseEntity<List<Vehicle>> searchVehiclesByColor(@RequestParam String color){
        List<Vehicle> vehicles = vehicleService.searchVehiclesByColor(color);
        if(!vehicles.isEmpty()){
            return new ResponseEntity<>(vehicles, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    @GetMapping("/search/vehicletype")
    public ResponseEntity<List<Vehicle>> searchVehiclesByVehicleType(@RequestParam String type){
        List<Vehicle> vehicles = vehicleService.searchVehiclesByType(type);
        if(!vehicles.isEmpty()){
            return new ResponseEntity<>(vehicles, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    @GetMapping("/search/minprice")
    public ResponseEntity<List<Vehicle>> searchVehiclesByMinPrice(@RequestParam BigDecimal minPrice){
        List<Vehicle> vehicles = vehicleService.searchVehiclesByMinPrice(minPrice);
        if(!vehicles.isEmpty()){
            return new ResponseEntity<>(vehicles, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    @GetMapping("/search/maxprice")
    public ResponseEntity<List<Vehicle>> searchVehiclesByMaxPrice(@RequestParam BigDecimal maxPrice){
        List<Vehicle> vehicles = vehicleService.searchVehiclesByMaxPrice(maxPrice);
        if(!vehicles.isEmpty()){
            return new ResponseEntity<>(vehicles, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    @GetMapping("/search/minyear")
    public ResponseEntity<List<Vehicle>> searchVehiclesByMinYear(@RequestParam int minYear){
        List<Vehicle> vehicles = vehicleService.searchVehiclesByMinYear(minYear);
        if(!vehicles.isEmpty()){
            return new ResponseEntity<>(vehicles, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    @GetMapping("/search/maxyear")
    public ResponseEntity<List<Vehicle>> searchVehiclesByMaxYear(@RequestParam int maxYear){
        List<Vehicle> vehicles = vehicleService.searchVehiclesByMaxYear(maxYear);
        if(!vehicles.isEmpty()){
            return new ResponseEntity<>(vehicles, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    @GetMapping("/search/minmiles")
    public ResponseEntity<List<Vehicle>> searchVehiclesByMinMileage(@RequestParam int minMiles){
        List<Vehicle> vehicles = vehicleService.searchVehiclesByMinMileage(minMiles);
        if(!vehicles.isEmpty()){
            return new ResponseEntity<>(vehicles, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    @GetMapping("/search/maxmiles")
    public ResponseEntity<List<Vehicle>> searchVehiclesByMaxMileage(@RequestParam int maxMiles){
        List<Vehicle> vehicles = vehicleService.searchVehiclesByMaxMileage(maxMiles);
        if(!vehicles.isEmpty()){
            return new ResponseEntity<>(vehicles, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    @GetMapping("/search/vin")
    public ResponseEntity<Optional<Vehicle>> searchVehiclesByMaxMileage(@RequestParam String vin){
        Optional<Vehicle> vehicles = vehicleService.searchVehiclesByVin(vin);
        if(!vehicles.isEmpty()){
            return new ResponseEntity<>(vehicles, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    /* POST */

    @PostMapping
    public ResponseEntity<Vehicle> createVehicle(@RequestBody @Valid Vehicle newVehicle){
        Vehicle vehicle = vehicleService.create(newVehicle);

        return new ResponseEntity<>(vehicle, HttpStatus.CREATED);
    }

    /* DELETE */
    @DeleteMapping("/{vin}")
    public ResponseEntity<Void> deleteMovie(@PathVariable String vin){
        boolean deleteSuccessful = vehicleService.delete(vin);

        if(deleteSuccessful){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /* PUT */
    @PutMapping("/{vin}")
    public ResponseEntity<Vehicle> updateVehicle(@RequestBody @Valid Vehicle updatedVehicle, @PathVariable String vin){
        Vehicle updateVehicle = vehicleService.update(vin, updatedVehicle);

        if(updateVehicle == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else{
            return new ResponseEntity<>(updatedVehicle, HttpStatus.OK);
        }
    }

}
