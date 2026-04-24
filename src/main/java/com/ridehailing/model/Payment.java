package com.ridehailing.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "payments")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "ride_id")
    private Ride ride;

    private Double amount;

    @Column(name = "payment_method")
    private String paymentMethod;

    private String status;

    @Column(name = "paid_at")
    private LocalDateTime paidAt;
}
