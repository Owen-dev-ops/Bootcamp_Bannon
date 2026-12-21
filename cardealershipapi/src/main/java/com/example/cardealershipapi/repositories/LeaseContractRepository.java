package com.example.cardealershipapi.repositories;

import com.example.cardealershipapi.entities.LeaseContract;
import com.example.cardealershipapi.entities.SalesContract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeaseContractRepository extends JpaRepository<LeaseContract, Long> {
    List<LeaseContract> findByLeaseContractId(int id);
}
