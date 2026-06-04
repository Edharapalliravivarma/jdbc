package com.daoimpl;

import java.sql.*;
import java.util.Scanner;

import com.dao.TrainDao;
import com.util.DBConnection;

public class TrainDaoImpl implements TrainDao {

    Scanner sc = new Scanner(System.in);

    @Override
    public void addTrain() {

        try(Connection con =
                DBConnection.getConnection()) {

            System.out.print("Train Name : ");
            String name = sc.nextLine();

            System.out.print("Source : ");
            String source = sc.nextLine();

            System.out.print("Destination : ");
            String destination = sc.nextLine();

            System.out.print("Seats : ");
            int seats = sc.nextInt();

            String query =
             "insert into train(train_name,source,destination,seats) values(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1,name);
            ps.setString(2,source);
            ps.setString(3,destination);
            ps.setInt(4,seats);

            ps.executeUpdate();

            System.out.println("Train Added Successfully");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void viewTrains() {

        try(Connection con =
                DBConnection.getConnection()) {

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery("select * from train");

            while(rs.next()) {

                System.out.println(
                        rs.getInt(1)+" "
                      + rs.getString(2)+" "
                      + rs.getString(3)+" "
                      + rs.getString(4)+" "
                      + rs.getInt(5));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteTrain(int trainId) {

        try(Connection con =
                DBConnection.getConnection()) {

            PreparedStatement ps =
             con.prepareStatement(
             "delete from train where train_id=?");

            ps.setInt(1, trainId);

            ps.executeUpdate();

            System.out.println("Train Deleted");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}