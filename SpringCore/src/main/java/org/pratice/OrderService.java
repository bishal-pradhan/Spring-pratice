package org.pratice;


import Payment.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

//@Component

public class OrderService {

   private PaymentService paymentService;


   public OrderService(PaymentService paymentService){
       this.paymentService=paymentService;

   }
   public void setPaymentService(PaymentService paymentService){
       this.paymentService=paymentService;


   }
   public void placeOrder(){
       paymentService.pay();
       System.out.println("Order is placed Thank You !");
   }
}
