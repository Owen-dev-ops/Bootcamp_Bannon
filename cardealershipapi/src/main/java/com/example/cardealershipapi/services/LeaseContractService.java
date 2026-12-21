package com.example.cardealershipapi.services;

import com.example.cardealershipapi.entities.LeaseContract;
import com.example.cardealershipapi.repositories.LeaseContractRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaseContractService {
    @Autowired
    LeaseContractRepository leaseContractRepository;

    /* SEARCH */
    public List<LeaseContract> getAllLeaseContracts() {
        List<LeaseContract> leaseContracts = leaseContractRepository.findAll();
        return leaseContracts;
    }

    public List<LeaseContract> findByLeaseContractsById(int id) {
        return leaseContractRepository.findByLeaseContractId(id);
    }

    /* POST */
    public LeaseContract create(LeaseContract leaseContract) {
        LeaseContract newLeaseContract = leaseContractRepository.save(leaseContract);

        return newLeaseContract;
    }
}
