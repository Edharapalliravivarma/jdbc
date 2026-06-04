package com.entity;

public class Train {

    private int trainId;
    private String trainName;
    private String source;
    private String destination;
    private int seats;

    public Train() {}

    public Train(String trainName,
                 String source,
                 String destination,
                 int seats) {

        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.seats = seats;
    }

    // Getters and Setters
}