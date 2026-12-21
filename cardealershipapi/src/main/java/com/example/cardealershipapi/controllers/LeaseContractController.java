package com.example.cardealershipapi.controllers;

import com.example.cardealershipapi.entities.LeaseContract;
import com.example.cardealershipapi.services.LeaseContractService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leasecontracts")
public class LeaseContractController {
    @Autowired
    LeaseContractService leaseContractService;


    /* GET */
    @GetMapping
    public ResponseEntity<List<LeaseContract>> getAllLeaseContracts(){
        List<LeaseContract> leaseContracts = leaseContractService.getAllLeaseContracts();
        return new ResponseEntity<>(leaseContracts, HttpStatus.OK);
    }

    @GetMapping("/search/id")
    public ResponseEntity<List<LeaseContract>> searchLeaseContractsById(@RequestParam int id){
        List<LeaseContract> leaseContract = leaseContractService.findByLeaseContractsById(id);
        if(!leaseContract.isEmpty()){
            return new ResponseEntity<>(leaseContract, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    /* POST */

    @PostMapping
    public ResponseEntity<LeaseContract> createLeaseContract(@RequestBody @Valid LeaseContract newLeaseContract){
        LeaseContract leaseContract = leaseContractService.create(newLeaseContract);

        return new ResponseEntity<>(leaseContract, HttpStatus.CREATED);
    }
}
