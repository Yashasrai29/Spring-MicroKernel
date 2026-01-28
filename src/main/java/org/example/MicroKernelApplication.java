package org.example;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.example.core.Payment;
import org.example.core.Plugin;
import org.example.demo.service.Vehicle;
import org.example.dto.PaymentClass;
import org.example.dto.PaymentDto;
import org.example.enums.PaymentTypeEnum;
import org.example.plugins.payments.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@SpringBootApplication
@RequiredArgsConstructor
@RequestMapping(path = "microkernel")
public class MicroKernelApplication {
    private final List<Plugin> plugins;

    private final List<Payment> payments;

    private final Vehicle vehicle;


    @GetMapping(path = "payments")
    public List<PaymentClass> getPayments(){
        List<PaymentClass> paymentClasses = new ArrayList<>();
        payments.forEach(payment -> {
            PaymentClass paymentClass = new PaymentClass();
            paymentClass.setName(payment.getClass().getSimpleName());
            paymentClasses.add(paymentClass);
        });
        return paymentClasses;
    }

    @PostMapping(path = "process")
    public Boolean processPayment(@RequestBody PaymentDto paymentDto){
        PaymentTypeEnum typeEnum = paymentDto.getType();
        switch(typeEnum){
            case UPI -> {
                Payment upi = new UPI();
                upi.processPayment(paymentDto, payments);
                return true;
            }
            case PAYPAL -> {
                Payment paypal = new Paypal();
                paypal.processPayment(paymentDto, payments);
                return true;
            }
            case DEBIT_CARD -> {
                Payment debitCard = new DebitCard();
                debitCard.processPayment(paymentDto, payments);
                return true;
            }
            case CREDIT_CARD -> {
                Payment creditCard = new CreditCard();
                creditCard.processPayment(paymentDto, payments);
                return true;
            }
            case NET_BANKING -> {
                Payment netBaning = new NetBanking();
                netBaning.processPayment(paymentDto, payments);
                return true;
            }
            default -> {
                return false;
            }
        }
    }

    public static void main(String[] args) {
        SpringApplication.run(MicroKernelApplication.class, args);
    }

    @PostConstruct
    public void initialize(){
        plugins.forEach(plugin -> {
            plugin.initialize();
        });
    }

}