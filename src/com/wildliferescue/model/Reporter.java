package com.wildliferescue.model;

import com.wildliferescue.exception.InvalidIncidentDataException;

// A member of the public or a staff member who reports an incident.
public class Reporter extends Person {

    private String email;

    public Reporter(String name, String contactNumber, String email)
            throws InvalidIncidentDataException {
        super(name, contactNumber);

        if (name == null || name.isBlank()) {
            throw new InvalidIncidentDataException("Reporter name cannot be empty.");
        }
        // Must be 10 digits starting with 0
        if (contactNumber == null || !contactNumber.matches("0\\d{9}")) {
            throw new InvalidIncidentDataException(
                    "Invalid contact number: '" + contactNumber + "'. Use 10 digits, e.g. 0771234567.");
        }
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String getRole() {
        return "Reporter";
    }
}