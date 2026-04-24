package com.ridehailing.factory;

import com.ridehailing.model.User;
import com.ridehailing.model.Driver;
import com.ridehailing.model.Passenger;

public class UserFactory {

    public static User createUser(String role) {
        if (role == null) {
            return null;
        }
        if (role.equalsIgnoreCase("DRIVER")) {
            User user = new User();
            user.setRole("DRIVER");
            return user;
        } else if (role.equalsIgnoreCase("PASSENGER")) {
            Passenger passenger = new Passenger();
            passenger.setRole("PASSENGER");
            return passenger;
        }
        return null;
    }
}
