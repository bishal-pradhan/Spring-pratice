package Payment;

import org.springframework.stereotype.Component;

@Component

public class Cardpayment  implements PaymentService{

    @Override
    public void pay() {
        System.out.println("Payment is done by Card");
    }
}
