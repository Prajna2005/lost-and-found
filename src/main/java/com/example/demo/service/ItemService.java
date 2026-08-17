package com.example.demo.service;

import com.example.demo.model.Item;
import com.example.demo.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    private final ItemRepository repo;

    public ItemService(ItemRepository repo) {
        this.repo = repo;
    }

    public Item save(Item item) {
        return repo.save(item);
    }

    public List<Item> getAllFound() {
        return repo.findByType("FOUND");
    }

    // Search FOUND items by name or brand
    public List<Item> searchLost(String name, String brand) {
        return repo.findByTypeAndNameContainingIgnoreCaseOrTypeAndBrandContainingIgnoreCase(
                "FOUND", name, "FOUND", brand);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}