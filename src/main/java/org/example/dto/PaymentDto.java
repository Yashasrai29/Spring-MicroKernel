package org.example.dto;

import lombok.Data;
import org.example.enums.PaymentTypeEnum;

@Data
public class PaymentDto {

    private PaymentTypeEnum type;

    private Paypal paypal;

    private UPI upi;

    private NetBanking netBanking;

    private DebitCard debitCard;

    private CreditCard creditCard;


    @Data
    public static class Paypal{
        private String paypalId;
    }

    @Data
    public static class UPI{
        private String upiId;
    }

    @Data
    public static class DebitCard{
        private Long cardNumber;
    }

    @Data
    public static class CreditCard{
        private Long cardNumber;
    }

    @Data
    public static class NetBanking{
        private Long accountNumber;
        private Long ifscCode;
        private Integer CIN;
    }


}
