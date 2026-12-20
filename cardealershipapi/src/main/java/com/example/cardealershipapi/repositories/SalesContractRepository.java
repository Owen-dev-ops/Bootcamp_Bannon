package com.example.cardealershipapi.repositories;

import com.example.cardealershipapi.entities.SalesContract;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalesContractRepository extends JpaRepository<SalesContract, Long> {
}
