package org.example.uitls;

import lombok.RequiredArgsConstructor;
import org.example.core.Payment;
import org.example.enums.PaymentTypeEnum;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Random;

//@Component
@RequiredArgsConstructor
public class PaymentsUtils {
    public static Boolean hasPayment(PaymentTypeEnum type, List<Payment> payments){
        boolean anyMatch = payments.stream()
                .anyMatch(payment -> payment.getClass().getSimpleName().equals(type.getValue()));
        return anyMatch;
    }

    public static Integer getRandom(){
        return new Random().nextInt(0, 99999);
    }
}
