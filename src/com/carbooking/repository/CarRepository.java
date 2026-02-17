package com.carbooking.repository;

import com.carbooking.model.Car;
import com.carbooking.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarRepository {

    // Add Car
    public void addCar(Car car) {
        String sql = "INSERT INTO cars (brand, model, type, price_per_day, availability_status) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, car.getBrand());
            ps.setString(2, car.getModel());
            ps.setString(3, car.getType());
            ps.setBigDecimal(4, car.getPricePerDay());
            ps.setString(5, car.getAvailabilityStatus());

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View All Cars
    public List<Car> getAllCars() {
        List<Car> cars = new ArrayList<>();
        String sql = "SELECT * FROM cars";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Car car = new Car(
                        rs.getInt("car_id"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getString("type"),
                        rs.getBigDecimal("price_per_day"),
                        rs.getString("availability_status")
                );
                cars.add(car);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cars;
    }

    // Get Car By ID
    public Car getCarById(int id) {
        String sql = "SELECT * FROM cars WHERE car_id = ?";
        Car car = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                car = new Car(
                        rs.getInt("car_id"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getString("type"),
                        rs.getBigDecimal("price_per_day"),
                        rs.getString("availability_status")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return car;
    }

    // Update Car Availability
    public void updateAvailability(int carId, String status) {
        String sql = "UPDATE cars SET availability_status = ? WHERE car_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, carId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete Car
    public void deleteCar(int id) {
        String sql = "DELETE FROM cars WHERE car_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}