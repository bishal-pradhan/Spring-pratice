package org.pratice;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component

@Scope("singleton")

public class OrderService {
    public OrderService(){
        System.out.println("Constructer is Created");
    }
    public  void placeOrder(){
        System.out.println("PLaceed");
    }

}
