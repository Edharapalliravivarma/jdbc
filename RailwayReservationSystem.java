package com.codegnan;

import java.util.Scanner;

import com.daoimpl.*;

public class RailwayReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TrainDaoImpl trainDao =
                new TrainDaoImpl();

        ReservationDaoImpl reservationDao =
                new ReservationDaoImpl();

        while(true) {

            System.out.println("\n===== Railway Reservation =====");

            System.out.println("1.Add Train");
            System.out.println("2.View Trains");
            System.out.println("3.Book Ticket");
            System.out.println("4.View Reservations");
            System.out.println("5.Cancel Reservation");
            System.out.println("6.Exit");
            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch(Exception e) {
                System.out.println("Enter a valid number!");
                continue;
            } 

            switch(choice) {

            case 1:
                trainDao.addTrain();
                break;

            case 2:
                trainDao.viewTrains();
                break;

            case 3:
                reservationDao.reserveTicket();
                break;

            case 4:
                reservationDao.viewReservations();
                break;

            case 5:
                System.out.print("Reservation Id:");
                int id=sc.nextInt();
                reservationDao.cancelReservation(id);
                break;

            case 6:
                System.exit(0);
            }
        }
    }
}