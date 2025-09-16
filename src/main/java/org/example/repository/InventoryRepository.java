package org.example.repository;

import org.example.entity.InventoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryRepository extends JpaRepository<InventoryEntity,Integer> {
    @Query(value ="select * from Inventory where item_id=?1", nativeQuery = true)
    InventoryEntity findByItemId(Integer itemId);
}
