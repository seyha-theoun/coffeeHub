package org.example.coffeehub.service;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.example.coffeehub.model.Coffee;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Getter
@Setter
@AllArgsConstructor
public class CoffeeService {

    private final List<Coffee> coffees;
    public List<Coffee> getAllCoffee() {
        return coffees;
    }
}