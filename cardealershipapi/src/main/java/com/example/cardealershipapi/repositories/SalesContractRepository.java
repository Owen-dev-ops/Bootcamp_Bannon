package com.example.cardealershipapi.repositories;

import com.example.cardealershipapi.entities.SalesContract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SalesContractRepository extends JpaRepository<SalesContract, Long> {
    List<SalesContract> findBySalesContractId(int id);
}
