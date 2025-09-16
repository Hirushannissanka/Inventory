package org.example.controller;

import org.example.dto.Inventory;
import org.example.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("inventory")
public class InventoryController {
    @Autowired
    private InventoryService inventoryService;

    @PostMapping("add")
    public void addInventory(@RequestBody Inventory inventory) {
        inventoryService.addInventory(inventory);
    }
    @GetMapping("/getitems")
    public List<Inventory> getItems() {
        return inventoryService.getAllItems();
    }
    @GetMapping("/getitemid/{id}")
    public Inventory getByItemId(@PathVariable int id) {
       return inventoryService.getItemByItemId(id);

    }

    @PutMapping("/updateitem")
    public Inventory updateItem(@RequestBody Inventory inventory) {
        return  inventoryService.updateItem(inventory);
    }

    @DeleteMapping("delete/{id}")
    public String deleteItem(@PathVariable int id) {
        return inventoryService.deleteItem(id);
    }


}
