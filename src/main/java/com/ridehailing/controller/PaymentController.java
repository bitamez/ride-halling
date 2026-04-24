package com.ridehailing.controller;

import com.ridehailing.dto.PaymentDTO;
import com.ridehailing.model.Payment;
import com.ridehailing.service.PaymentService;
import com.ridehailing.strategy.CardPayment;
import com.ridehailing.strategy.CashPayment;
import com.ridehailing.strategy.PaymentStrategy;
import com.ridehailing.strategy.WalletPayment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/process")
    public Payment processPayment(@RequestBody PaymentDTO paymentDTO) {
        Payment payment = new Payment();
        // Assuming ride is fetched and set properly in real scenario
        payment.setAmount(paymentDTO.getAmount());
        payment.setPaymentMethod(paymentDTO.getPaymentMethod());
        
        PaymentStrategy strategy;
        switch (paymentDTO.getPaymentMethod().toUpperCase()) {
            case "CARD":
                strategy = new CardPayment();
                break;
            case "WALLET":
                strategy = new WalletPayment();
                break;
            case "CASH":
            default:
                strategy = new CashPayment();
                break;
        }

        return paymentService.processPayment(payment, strategy);
    }
}
