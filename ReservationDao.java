package com.dao;

public interface ReservationDao {

    void reserveTicket();

    void viewReservations();

    void cancelReservation(int reservationId);
}