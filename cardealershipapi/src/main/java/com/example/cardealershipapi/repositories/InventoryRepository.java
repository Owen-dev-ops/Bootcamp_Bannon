package com.example.cardealershipapi.repositories;

import com.example.cardealershipapi.entities.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
}
