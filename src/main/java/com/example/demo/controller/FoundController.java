package com.example.demo.controller;

import com.example.demo.model.Item;
import com.example.demo.service.ItemService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/found")
public class FoundController {

    private final ItemService service;

    public FoundController(ItemService service) {
        this.service = service;
    }

    // List all found items
    @GetMapping
    public String listFound(Model model) {
        model.addAttribute("items", service.getAllFound());
        return "found";
    }

    // Show form to add a found item
    @GetMapping("/add")
    public String addForm() {
        return "found_add";
    }

    // Handle form submission
    @PostMapping("/add")
    public String addFound(@RequestParam String name,
                           @RequestParam String brand,
                           @RequestParam String details,
                           @RequestParam String founderName,
                           @RequestParam String founderContact) {

        Item item = new Item();
        item.setType("FOUND");
        item.setName(name);
        item.setBrand(brand);
        item.setDetails(details);
        item.setFounderName(founderName);
        item.setFounderContact(founderContact);

        service.save(item);
        return "redirect:/found";
    }

    // Delete a found item
    @PostMapping("/delete/{id}")
    public String deleteFound(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/found";
    }
}