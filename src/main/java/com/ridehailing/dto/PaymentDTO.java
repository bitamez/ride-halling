package com.ridehailing.dto;

import lombok.Data;
import java.util.UUID;

@Data
public class PaymentDTO {
    private UUID rideId;
    private Double amount;
    private String paymentMethod;
}
