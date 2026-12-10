package Payment;

import org.springframework.stereotype.Component;

@Component

public class UpiService implements PaymentService{

    @Override
    public void pay() {
        System.out.println("Payment done in UPI");
    }
}
