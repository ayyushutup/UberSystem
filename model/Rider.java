package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

import model.User;

public class Rider extends User {
    private final List<Location> savedLocations;

    public Rider(String userId, String name, String emailId, String phoneNumber, String passwordHash, List<Location> savedLocations) {
        super(userId, name, emailId, phoneNumber, passwordHash);
        this.savedLocations = new ArrayList<>(savedLocations);
    }

    public List<Location> getSavedLocations() {return Collections.unmodifiableList(savedLocations); }


    
}
