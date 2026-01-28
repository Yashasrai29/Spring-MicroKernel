package org.example.core;

import org.example.dto.PaymentDto;

import java.util.List;

public interface Payment {

    void processPayment(PaymentDto paymentDto, List<Payment> payments);
}
