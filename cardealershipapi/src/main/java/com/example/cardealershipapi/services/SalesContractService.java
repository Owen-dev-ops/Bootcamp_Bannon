package com.example.cardealershipapi.services;

import com.example.cardealershipapi.entities.SalesContract;
import com.example.cardealershipapi.repositories.SalesContractRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SalesContractService {
    @Autowired
    SalesContractRepository salesContractRepository;

    /* SEARCH */
    public List<SalesContract> getAllSalesContracts(){
        List<SalesContract> salesContracts = salesContractRepository.findAll();
        return salesContracts;
    }

    public List<SalesContract> getSalesContractsById(int id){
        return salesContractRepository.findBySalesContractId(id);
    }

    /* POST */
    public SalesContract create(SalesContract salesContract){
        SalesContract newSalesContract = salesContractRepository.save(salesContract);

        return newSalesContract;
    }
}
