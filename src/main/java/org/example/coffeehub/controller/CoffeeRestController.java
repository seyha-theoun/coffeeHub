package org.example.coffeehub.controller;

import org.example.coffeehub.model.Coffee;
import org.example.coffeehub.service.CoffeeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/coffee")
public class CoffeeRestController {

    private final CoffeeService coffeeService;

    public CoffeeRestController(CoffeeService coffeeService) {
        this.coffeeService = coffeeService;
    }
    @GetMapping
    public List<Coffee> getCoffee() {
        return coffeeService.getAllCoffee();
    }
}