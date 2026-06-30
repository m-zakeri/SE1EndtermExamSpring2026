package factories;

import models.Payment;
import models.CryptoPayment;
import models.CashPayment;

public class PaymentFactory {
    public Payment createPayment(String type) {
        if (type.equals("crypto")) {
            return new CryptoPayment();
        } else if (type.equals("cash")) {
            return new CashPayment();
        }
        return null;
    }
}