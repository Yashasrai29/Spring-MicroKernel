package org.example.plugins.payments;

import org.example.core.Payment;
import org.example.dto.PaymentDto;
import org.example.uitls.PaymentsUtils;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CreditCard implements Payment {

    @Override
    public void processPayment(PaymentDto paymentDto, List<Payment> payments) {
        if (!PaymentsUtils.hasPayment(paymentDto.getType(), payments)) {
            throw new RuntimeException("Payment not Allowed");
        }
        System.out.println("Processing Credit card payments");
    }
}
