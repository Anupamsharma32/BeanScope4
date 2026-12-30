package org.example;


import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component

@Lazy
public class PayementService {
    OrderService orderService;
    public PayementService(OrderService orderService){
        this.orderService=orderService;
    }
    public void pay(){
        System.out.println("Paying....");
        orderService.getOrderDetails();
    }
}
