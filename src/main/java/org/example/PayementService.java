package org.example;


import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class PayementService {
    public PayementService(){
        System.out.println("PaymentService Created");
    }
    public void pay(){
        System.out.println("Paying....");
    }
}
