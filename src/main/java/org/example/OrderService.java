package org.example;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class OrderService {
    PayementService payementService;
    public OrderService(PayementService payementService){
        this.payementService=payementService;
        System.out.println("Order service created");
    }
    public void placeOrder(){
        System.out.println("order placed");
    }
}
