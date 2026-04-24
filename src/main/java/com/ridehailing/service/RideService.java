package com.ridehailing.service;

import com.ridehailing.model.Ride;
import com.ridehailing.repository.RideRepository;
import com.ridehailing.singleton.RideManager;
import com.ridehailing.observer.RideNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RideService {

    @Autowired
    private RideRepository rideRepository;

    private final RideNotificationService notificationService;

    public RideService() {
        this.notificationService = new RideNotificationService();
        // In a real application, you would register actual observers here
        // e.g. notificationService.registerObserver(new UserObserver(...));
    }

    public Ride requestRide(Ride ride) {
        ride.setStatus("REQUESTED");
        Ride savedRide = rideRepository.save(ride);
        
        // Use Singleton RideManager to keep track of active rides
        RideManager.getInstance().addRide(savedRide);
        
        // Use Observer pattern to notify about status change
        notificationService.statusChanged(ride.getStatus());
        
        return savedRide;
    }

    public Ride updateRideStatus(UUID rideId, String newStatus) {
        Ride ride = rideRepository.findById(rideId).orElseThrow(() -> new RuntimeException("Ride not found"));
        ride.setStatus(newStatus);
        Ride updatedRide = rideRepository.save(ride);
        
        if ("COMPLETED".equals(newStatus) || "CANCELLED".equals(newStatus)) {
            RideManager.getInstance().removeRide(rideId);
        }
        
        notificationService.statusChanged(newStatus);
        return updatedRide;
    }

    public List<Ride> getAllRides() {
        return rideRepository.findAll();
    }
}
