package com.ridehailing.service;

import com.ridehailing.model.Payment;
import com.ridehailing.repository.PaymentRepository;
import com.ridehailing.strategy.PaymentStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    public Payment processPayment(Payment payment, PaymentStrategy paymentStrategy) {
        boolean success = paymentStrategy.pay(payment.getAmount());
        if (success) {
            payment.setStatus("COMPLETED");
            payment.setPaidAt(LocalDateTime.now());
        } else {
            payment.setStatus("FAILED");
        }
        return paymentRepository.save(payment);
    }
}
