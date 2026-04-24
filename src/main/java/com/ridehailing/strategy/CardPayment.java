package com.ridehailing.strategy;

public class CardPayment implements PaymentStrategy {
    @Override
    public boolean pay(Double amount) {
        System.out.println("Paid " + amount + " using CARD.");
        return true;
    }
}
