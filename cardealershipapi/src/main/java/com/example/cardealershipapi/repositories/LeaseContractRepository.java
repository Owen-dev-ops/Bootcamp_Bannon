package com.example.cardealershipapi.repositories;

import com.example.cardealershipapi.entities.LeaseContract;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaseContractRepository extends JpaRepository<LeaseContract, Long> {
}
