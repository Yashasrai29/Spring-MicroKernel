package org.example.plugins.payments;

import org.example.core.Payment;
import org.example.dto.PaymentDto;
import org.example.uitls.PaymentsUtils;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
@ConditionalOnProperty(name = "payments.upi.allowed", havingValue = "true", matchIfMissing = false)
//@Profile("dev")
public class UPI implements Payment {


    @Override
    public void processPayment(PaymentDto paymentDto, List<Payment> payments) {
        if (!PaymentsUtils.hasPayment(paymentDto.getType(),payments)) {
            throw new RuntimeException("Payment not Allowed");
        }
        System.out.println("Processing UPI payments");
    }
}
