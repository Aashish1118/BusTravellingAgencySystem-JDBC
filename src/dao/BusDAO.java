package dao;
import entity.Bus;
import util.DBconnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BusDAO {


    public List<Bus> getAllBuses() {
        List<Bus> buses = new ArrayList<>();
        String query = "SELECT * FROM buses";
        try(Connection connection = DBconnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(query))
        {

            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String busName = rs.getString("bus_name");
                String source = rs.getString("source");
                String destination = rs.getString("destination");
                int availableSeats = rs.getInt("available_seats");
                double fare = rs.getDouble("fare");
                Bus bus = new Bus(id, busName, source, destination, availableSeats, fare);
                buses.add(bus);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return buses;
    }

    public List<Bus> searchBus(String Source, String Destination) {
        List<Bus> buses=new ArrayList<>();
        String query = "SELECT * FROM buses WHERE source=? and destination=? ";
        try(Connection connection=DBconnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query)
            ){
            ps.setString(1,Source);
            ps.setString(2,Destination);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                int id=rs.getInt("id");
                String busName = rs.getString("bus_name");
                String source = rs.getString("source");
                String destination = rs.getString("destination");
                int availableSeats = rs.getInt("available_seats");
                double fare = rs.getDouble("fare");
                Bus bus=new Bus(id,busName,source,destination,availableSeats,fare);
                buses.add(bus);

            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return buses;
    }

    public void addBus(String bus_name,String source,String destination,int available_seats,double fare) {
        String query = "INSERT INTO buses(bus_name,source,destination,available_seats,fare) VALUES(?,?,?,?,?)";
        try (Connection connection = DBconnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(query))
        {
            ps.setString(1,bus_name);
            ps.setString(2,source);
            ps.setString(3,destination);
            ps.setInt(4,available_seats);
            ps.setDouble(5,fare);
            int rowsaffected=ps.executeUpdate();
            if ( rowsaffected>0){
                System.out.println("Bus added succesfully");
            }
            else {
                System.out.println("bus addition failed");
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }


    }
    public void addBus(Bus bus){
        String query = "INSERT INTO buses(id,bus_name,source,destination,available_seats,fare) VALUES(?,?,?,?,?,?)";
        try (Connection connection = DBconnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(query))
        {
            ps.setInt(1,bus.getId());
            ps.setString(2, bus.getBusName());
            ps.setString(3,bus.getSource());
            ps.setString(4,bus.getDestination());
            ps.setInt(5,bus.getAvailableSeats());
            ps.setDouble(6,bus.getFare());
            int rowsaffected=ps.executeUpdate();
            if ( rowsaffected>0){
                System.out.println("Bus added succesfully");
            }
            else {
                System.out.println("bus addition failed");
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
    }

    public void updateFare(int id,double fare){
        String query="UPDATE buses SET fare=? WHERE id=?";
        try(Connection connection=DBconnection.getConnection();
        PreparedStatement ps=connection.prepareStatement(query))
        {
            ps.setInt(2,id);
            ps.setDouble(1,fare);
            int rowsaffected=ps.executeUpdate();
            if(rowsaffected>0) System.out.println("fare updated succesfully");
            else System.out.println("fare updation failed");
        }
        catch(SQLException e){
            e.printStackTrace();
        }

    }

    public void deleteBus(int id){
        String query="DELETE  FROM buses WHERE  id=?";
        try(Connection connection=DBconnection.getConnection();
            PreparedStatement ps=connection.prepareStatement(query))
        {
            ps.setInt(1,id);

            int rowsaffected=ps.executeUpdate();
            if(rowsaffected>0) System.out.println("bus deleted succesfully");
            else System.out.println("bus deletion failed");
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }

    public Bus getBusById(int bus_id) {

        String query = "SELECT * FROM buses WHERE id=?";
        try (Connection connection = DBconnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(query)
        ) {
            ps.setInt(1, bus_id);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int id = rs.getInt("id");
                String busName = rs.getString("bus_name");
                String source = rs.getString("source");
                String destination = rs.getString("destination");
                int availableSeats = rs.getInt("available_seats");
                double fare = rs.getDouble("fare");
                return new Bus(id, busName, source, destination, availableSeats, fare);

            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }
}