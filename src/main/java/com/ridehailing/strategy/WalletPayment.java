package com.ridehailing.strategy;

public class WalletPayment implements PaymentStrategy {
    @Override
    public boolean pay(Double amount) {
        System.out.println("Paid " + amount + " using WALLET.");
        return true;
    }
}
