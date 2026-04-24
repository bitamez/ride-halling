package com.ridehailing.service;

import com.ridehailing.model.Driver;
import com.ridehailing.repository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DriverService {

    @Autowired
    private DriverRepository driverRepository;

    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    public Driver registerDriver(Driver driver) {
        return driverRepository.save(driver);
    }
}
