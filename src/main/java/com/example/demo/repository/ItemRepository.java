package com.example.demo.repository;

import com.example.demo.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long> {

    // Get all items by type
    List<Item> findByType(String type);

    // Search items by type AND (name contains OR brand contains), case-insensitive
    List<Item> findByTypeAndNameContainingIgnoreCaseOrTypeAndBrandContainingIgnoreCase(
            String type1, String name, String type2, String brand);
}