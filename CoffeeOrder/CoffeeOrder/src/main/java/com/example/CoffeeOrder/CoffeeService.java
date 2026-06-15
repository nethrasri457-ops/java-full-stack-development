package com.example.CoffeeOrder;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Service
public class CoffeeService {
    private List<String> orders=new ArrayList<>();

    //business logic :add a coffee order
    public String orderCoffee(String type){
        orders.add(type);
        return "order placed for: "+type;
    }
    //business logic:list all orders
    public List<String> getOrders(){
        return orders;
    }
}
