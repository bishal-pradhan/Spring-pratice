package org.pratice;

import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private PaytemService payment;

    public OrderService(PaytemService payment){
        this.payment=payment;
    }
    public void Orderplace(){
        payment.pay();
        System.out.println("Order Placed");
    }


}
