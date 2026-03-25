package com.example.online_grocery_management.service;

import com.example.online_grocery_management.entity.GroceryItem;
import com.example.online_grocery_management.exception.ResourceNotFoundException;
import com.example.online_grocery_management.repository.GroceryItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GroceryItemService {

    private final GroceryItemRepository repo;

    public GroceryItem create(GroceryItem item) {
        return repo.save(item);
    }

    public List<GroceryItem> getAll() {
        return repo.findAll();
    }

    public GroceryItem getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found"));
    }

    public GroceryItem update(Long id, GroceryItem updated) {
        GroceryItem item = getById(id);
        item.setName(updated.getName());
        item.setCategory(updated.getCategory());
        item.setPrice(updated.getPrice());
        item.setQuantity(updated.getQuantity());
        return repo.save(item);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}

