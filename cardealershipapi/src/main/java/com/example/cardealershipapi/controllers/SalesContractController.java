package com.example.cardealershipapi.controllers;

import com.example.cardealershipapi.entities.SalesContract;
import com.example.cardealershipapi.services.SalesContractService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/salescontracts")
public class SalesContractController {
    @Autowired
    private SalesContractService salesContractService;

    /* GET */
    @GetMapping
    public ResponseEntity<List<SalesContract>> getAllSalesContracts(){
        List<SalesContract> salesContracts = salesContractService.getAllSalesContracts();
        return new ResponseEntity<>(salesContracts, HttpStatus.OK);
    }

    @GetMapping("/search/id")
    public ResponseEntity<List<SalesContract>> searchSalesContractsById(@RequestParam int id){
        List<SalesContract> salesContract = salesContractService.getSalesContractsById(id);
        if(!salesContract.isEmpty()){
            return new ResponseEntity<>(salesContract, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    /* POST */

    @PostMapping
    public ResponseEntity<SalesContract> createSalesContract(@RequestBody @Valid SalesContract newSalesContract){
        SalesContract salesContract = salesContractService.create(newSalesContract);

        return new ResponseEntity<>(salesContract, HttpStatus.CREATED);
    }
}
