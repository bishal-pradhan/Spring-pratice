package org.pratice;

import Payment.Cardpayment;
import Payment.PaymentService;
import Payment.UpiService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan("org.pratice")

public class Config {
    @Bean

    public User createUser(){
        return new User("Bishal", 23);
    }
//    @Bean
//
//    public PaymentService createCardpayment(){
//        return new Cardpayment();
//    }
    @Bean

    public PaymentService createUpiService(){
        return new UpiService();
    }
    @Bean
    public OrderService createOrderService( PaymentService paymentService){
        return  new OrderService(paymentService);
    }


}
