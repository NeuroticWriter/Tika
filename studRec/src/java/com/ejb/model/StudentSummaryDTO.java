package com.ejb.model;

import java.io.Serializable;

public class StudentSummaryDTO implements Serializable {
    private final String name;
    private final String email;
    private final String address;
    private final String city;
    private final String state;
    private final String phone;

    /**
     * Constructor for JPQL 'SELECT NEW' expression.
     * The order and types of parameters must match the fields selected in the JPQL query.
     * @param name
     * @param email
     * @param address
     * @param city
     * @param state
     * @param phone
     */
    public StudentSummaryDTO(String name, String email, String address, String city, String state, String phone) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.city = city;
        this.state = state;
        this.phone = phone;
    }

    // --- Getters for all fields ---
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public String getPhone() {
        return phone;
    }

    // Optional: toString() for easy debugging (NetBeans can generate this)
    @Override
    public String toString() {
        return "StudentSummaryDTO{" +
               "name='" + name + '\'' +
               ", email='" + email + '\'' +
               ", address='" + address + '\'' +
               ", city='" + city + '\'' +
               ", state='" + state + '\'' +
               ", phone='" + phone + '\'' +
               '}';
    }
}