package com.ridehailing.strategy;

public interface PaymentStrategy {
    boolean pay(Double amount);
}
