package com.carbooking.model;


import java.math.BigDecimal;

public class Car {

    private int carId;
    private String brand;
    private String model;
    private String type;
    private BigDecimal pricePerDay;
    private String availabilityStatus;

    // Default Constructor
    public Car() {
    }

    // Constructor without ID (for insert)
    public Car(String brand, String model, String type, BigDecimal pricePerDay, String availabilityStatus) {
        this.brand = brand;
        this.model = model;
        this.type = type;
        this.pricePerDay = pricePerDay;
        this.availabilityStatus = availabilityStatus;
    }

    // Full Constructor
    public Car(int carId, String brand, String model, String type, BigDecimal pricePerDay, String availabilityStatus) {
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.type = type;
        this.pricePerDay = pricePerDay;
        this.availabilityStatus = availabilityStatus;
    }

    // Getters and Setters
    public int getCarId() {
        return carId;
    }

    public void setCarId(int carId) {
        this.carId = carId;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public BigDecimal getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(BigDecimal pricePerDay) {
        this.pricePerDay = pricePerDay;
    }

    public String getAvailabilityStatus() {
        return availabilityStatus;
    }

    public void setAvailabilityStatus(String availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }

    @Override
    public String toString() {
        return "Car{" +
                "carId=" + carId +
                ", brand='" + brand + '\'' +
                ", com.carbooking.com.carbooking.controller.controller.model='" + model + '\'' +
                ", type='" + type + '\'' +
                ", pricePerDay=" + pricePerDay +
                ", availabilityStatus='" + availabilityStatus + '\'' +
                '}';
    }
}