package org.example.coffeehub.config;

import org.example.coffeehub.model.Coffee;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Random;
import java.util.UUID;

@Configuration
public class CoffeeConfig {
    @Bean
    public Coffee expressCoffee() {
        return new Coffee(
                UUID.randomUUID().toString(),
                "Espresso",
                2.5,
                true
        );
    }
    @Bean
    public Coffee hotCoffee() {
        return new Coffee(
                UUID.randomUUID().toString(),
                "Hot Coffee",
                2.5,
                true
        );
    }
    @Bean
    public Coffee iceCoffee() {
        return new Coffee(
                UUID.randomUUID().toString(),
                "Ice Coffee",
                2.5,
                true
        );
    }
}
