package org.example.service;

import org.example.dto.Inventory;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface InventoryService {

    void addInventory(Inventory inventory);

    List<Inventory> getAllItems();

    Inventory updateItem( Inventory inventory);

    String deleteItem( Integer inventoryId);

     Inventory getItemByItemId(Integer id);
}
