package org.example.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.dto.Inventory;
import org.example.entity.InventoryEntity;
import org.example.repository.InventoryRepository;
import org.example.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class    InventoryServiceImpl implements InventoryService {
    @Autowired
    private InventoryRepository inventoryRepository;

    @Autowired
    private ObjectMapper objectMapper;


    @Override
    public void addInventory(Inventory inventory) {
        InventoryEntity inventoryEntity = objectMapper.convertValue(inventory, InventoryEntity.class);
        inventoryRepository.save(inventoryEntity);
    }

    @Override
    public List<Inventory> getAllItems() {
        List<InventoryEntity> inventoryList = inventoryRepository.findAll();
        return inventoryList.stream()
                .map(Inventory -> new Inventory(
                        Inventory.getId(),
                        Inventory.getItemId(),
                        Inventory.getProductId(),
                        Inventory.getQuantity()))
                .collect(Collectors.toList());
    }

    @Override
    public Inventory updateItem(Inventory inventory) {
        InventoryEntity inventoryEntity = objectMapper.convertValue(inventory, InventoryEntity.class);
        inventoryRepository.save(inventoryEntity);
        return objectMapper.convertValue(inventoryEntity, Inventory.class);
    }

    @Override
    public String deleteItem(Integer inventoryId) {
        if(inventoryRepository.existsById(inventoryId)) {
            inventoryRepository.deleteById(inventoryId);
            return "Inventory has been deleted";
        }
        return "Inventory not found";
    }

    @Override
    public Inventory getItemByItemId(Integer id) {
        InventoryEntity inventoryEntity = inventoryRepository.findByItemId(id);
        return objectMapper.convertValue(inventoryEntity, Inventory.class);
    }
}
