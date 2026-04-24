package com.ridehailing.dto;

import lombok.Data;
import java.util.UUID;

@Data
public class RideRequestDTO {
    private UUID passengerId;
    private UUID pickupLocationId;
    private UUID dropoffLocationId;
}
