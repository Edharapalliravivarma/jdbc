package com.entity;

public class Reservation {

    private int reservationId;
    private int passengerId;
    private int trainId;
    private String journeyDate;

    public Reservation() {}

    public Reservation(int passengerId,
                       int trainId,
                       String journeyDate) {

        this.passengerId = passengerId;
        this.trainId = trainId;
        this.journeyDate = journeyDate;
    }

    // Getters and Setters
}