package com.ridehailing.strategy;

public class CashPayment implements PaymentStrategy {
    @Override
    public boolean pay(Double amount) {
        System.out.println("Paid " + amount + " in CASH.");
        return true;
    }
}
