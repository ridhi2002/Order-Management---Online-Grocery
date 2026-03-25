package com.example.online_grocery_management.controller;

import com.example.online_grocery_management.entity.GroceryItem;
import com.example.online_grocery_management.service.GroceryItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
@RequiredArgsConstructor
public class GroceryItemController {

    private final GroceryItemService service;

    @PostMapping
    public GroceryItem create(@RequestBody GroceryItem item) {
        return service.create(item);
    }

    @GetMapping
    public List<GroceryItem> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public GroceryItem update(@PathVariable Long id, @RequestBody GroceryItem item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}

