package com.ridehailing.singleton;

import com.ridehailing.model.Ride;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.UUID;

public class RideManager {
    
    private static RideManager instance;
    private Map<UUID, Ride> activeRides;

    private RideManager() {
        activeRides = new ConcurrentHashMap<>();
    }

    public static synchronized RideManager getInstance() {
        if (instance == null) {
            instance = new RideManager();
        }
        return instance;
    }
    
    public void addRide(Ride ride) {
        activeRides.put(ride.getId(), ride);
    }
    
    public void removeRide(UUID rideId) {
        activeRides.remove(rideId);
    }
}
