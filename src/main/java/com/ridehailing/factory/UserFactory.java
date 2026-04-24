package com.ridehailing.factory;

import com.ridehailing.model.User;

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
            User user = new User();
            user.setRole("PASSENGER");
            return user;
        }
        return null;
    }
}
