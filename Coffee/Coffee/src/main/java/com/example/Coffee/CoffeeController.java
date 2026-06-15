package com.example.Coffee;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coffee")
@CrossOrigin("*")
public class CoffeeController {

    private final CoffeeService service;

    public CoffeeController(CoffeeService service) {
        this.service = service;
    }

    @PostMapping
    public Coffee orderCoffee(@RequestBody Coffee coffee) {
        return service.orderCoffee(coffee);
    }

    @GetMapping
    public List<Coffee> getCoffee() {
        return service.getOrders();
    }
}
