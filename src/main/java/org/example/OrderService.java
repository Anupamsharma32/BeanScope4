package org.example;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component

public class OrderService {
    PayementService payementService;
    public OrderService(@Lazy PayementService payementService){
        this.payementService=payementService;
        System.out.println("Order service created");
    }
    public void placeOrder(){
        payementService.pay();
        System.out.println("order placed");
    }
}
