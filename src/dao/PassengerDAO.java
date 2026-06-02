package dao;
import entity.Passenger;
import util.DBconnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PassengerDAO {
    public List<Passenger> viewPassengers() {
    List<Passenger> passengers=new ArrayList<>();
    String query="SELECT * from passengers";

        try (Connection connection = DBconnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(query))
        {
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                int id=rs.getInt("id");
                String name=rs.getString("name");
                int age=rs.getInt("age");
                String phone=rs.getString("phone");
                Passenger p=new Passenger(id,name,age,phone);
                passengers.add(p);
            }

        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return passengers;
    }

    public void addPassenger(String name,int age,String phone){
        String query="INSERT INTO passengers(name,age,phone) VALUES(?,?,?)";
        try(Connection connection = DBconnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query))
        {
            ps.setString(1,name);
            ps.setInt(2,age);
            ps.setString(3,phone);
            int rowsaffec=ps.executeUpdate();
            if(rowsaffec>0) System.out.println("data inserted succesfully");
            else System.out.println("data insertion failed");
        }
        catch (SQLException e){
            e.printStackTrace();
        }

    }

    public Passenger getPassengerById(int pid){
        String query="SELECT * from passengers WHERE id=?";
        try (Connection connection = DBconnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(query))
        {
            ps.setInt(1,pid);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                int id=rs.getInt("id");
                String name=rs.getString("name");
                int age=rs.getInt("age");
                String phone=rs.getString("phone");
                Passenger p=new Passenger(id,name,age,phone);
                return p;
            }

        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }
}
