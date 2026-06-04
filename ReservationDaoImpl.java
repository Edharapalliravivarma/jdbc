package com.daoimpl;

import java.sql.*;
import java.util.Scanner;

import com.dao.ReservationDao;
import com.util.DBConnection;

public class ReservationDaoImpl
implements ReservationDao {

    Scanner sc = new Scanner(System.in);

    @Override
    public void reserveTicket() {

        try(Connection con =
                DBConnection.getConnection()) {

        	System.out.print("Passenger Id : ");
        	int pid = Integer.parseInt(sc.nextLine());

        	System.out.print("Train Id : ");
        	int tid = Integer.parseInt(sc.nextLine());

        	System.out.print("Journey Date (yyyy-mm-dd) : ");
        	String date = sc.nextLine();           
        	PreparedStatement ps =
             con.prepareStatement(
             "insert into reservation(passenger_id,train_id,journey_date) values(?,?,?)");

            ps.setInt(1,pid);
            ps.setInt(2,tid);
            ps.setString(3,date);

            ps.executeUpdate();

            System.out.println("Reservation Successful");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void viewReservations() {

        try(Connection con =
                DBConnection.getConnection()) {

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(
                    "select * from reservation");

            while(rs.next()) {

                System.out.println(
                    rs.getInt(1)+" "
                  + rs.getInt(2)+" "
                  + rs.getInt(3)+" "
                  + rs.getDate(4));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void cancelReservation(int id) {

        try(Connection con =
                DBConnection.getConnection()) {

            PreparedStatement ps =
             con.prepareStatement(
             "delete from reservation where reservation_id=?");

            ps.setInt(1,id);

            ps.executeUpdate();

            System.out.println("Reservation Cancelled");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}