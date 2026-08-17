package com.example.demo.controller;

import com.example.demo.model.Item;
import com.example.demo.service.ItemService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/lost")
public class LostController {

    private final ItemService service;

    public LostController(ItemService service) {
        this.service = service;
    }

    @GetMapping
    public String lostForm() {
        return "lost";
    }

    @PostMapping
    public String submitLost(@RequestParam String name,
                             @RequestParam String brand,
                             Model model) {
        List<Item> results = service.searchLost(name, brand);
        model.addAttribute("results", results);
        return "lost_results";
    }
}