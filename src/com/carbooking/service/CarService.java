package com.carbooking.service;

import com.carbooking.model.Car;
import com.carbooking.repository.CarRepository;

import java.util.List;

public class CarService {

    private CarRepository carRepository = new CarRepository();

    public void addCar(Car car) {
        if (car.getPricePerDay() == null || car.getPricePerDay().doubleValue() <= 0) {
            System.out.println("Price per day must be greater than 0.");
            return;
        }

        if (car.getAvailabilityStatus() == null || car.getAvailabilityStatus().isEmpty()) {
            car.setAvailabilityStatus("AVAILABLE");
        }

        carRepository.addCar(car);
        System.out.println("Car added successfully!");
    }

    public List<Car> getAllCars() {
        return carRepository.getAllCars();
    }

    public Car getCarById(int id) {
        return carRepository.getCarById(id);
    }

    public void updateAvailability(int carId, String status) {
        Car car = carRepository.getCarById(carId);
        if (car == null) {
            System.out.println("Car not found!");
            return;
        }

        carRepository.updateAvailability(carId, status);
        System.out.println("Car availability updated to " + status);
    }

    public void deleteCar(int id) {
        Car car = carRepository.getCarById(id);
        if (car == null) {
            System.out.println("Car not found!");
            return;
        }

        carRepository.deleteCar(id);
        System.out.println("Car deleted successfully!");
    }
}