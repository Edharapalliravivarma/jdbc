package com.entity;

public class Passenger {

    private int passengerId;
    private String passengerName;
    private int age;
    private String gender;

    public Passenger() {}

    public Passenger(String passengerName,
                     int age,
                     String gender) {

        this.passengerName = passengerName;
        this.age = age;
        this.gender = gender;
    }

    // Getters and Setters
}