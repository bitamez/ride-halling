package com.ridehailing.controller;

import com.ridehailing.model.Ride;
import com.ridehailing.service.RideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rides")
public class RideController {

    @Autowired
    private RideService rideService;

    @PostMapping("/request")
    public Ride requestRide(@RequestBody Ride ride) {
        return rideService.requestRide(ride);
    }

    @GetMapping
    public List<Ride> getAllRides() {
        return rideService.getAllRides();
    }
}
