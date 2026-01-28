package org.example.enums;

public enum PaymentTypeEnum {


    PAYPAL("Paypal"), UPI("UPI"), DEBIT_CARD("DebitCard"), CREDIT_CARD("CreditCard"), NET_BANKING("NetBanking");


    private String value;

    PaymentTypeEnum(String value){
        this.value = value;
    }

    public String getValue(){
        return value;
    }
}
