package com.carbooking.controller;

import com.carbooking.model.Car;
import com.carbooking.model.Customer;
import com.carbooking.service.BookingService;
import com.carbooking.service.CarService;
import com.carbooking.service.CustomerService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;

public class CarBookingController {

    private static Scanner scanner = new Scanner(System.in);
    private static CustomerService customerService = new CustomerService();
    private static CarService carService = new CarService();
    private static BookingService bookingService = new BookingService();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== CAR BOOKING SYSTEM =====");
            System.out.println("1. Add Customer");
            System.out.println("2. View All Customers");
            System.out.println("3. Add Car");
            System.out.println("4. View All Cars");
            System.out.println("5. Book Car");
            System.out.println("6. View All Bookings");
            System.out.println("7. Cancel Booking");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addCustomer();
                    break;
                case 2:
                    viewCustomers();
                    break;
                case 3:
                    addCar();
                    break;
                case 4:
                    viewCars();
                    break;
                case 5:
                    bookCar();
                    break;
                case 6:
                    viewBookings();
                    break;
                case 7:
                    cancelBooking();
                    break;
                case 8:
                    System.out.println("Exiting Application...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static void addCustomer() {
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter Address: ");
        String address = scanner.nextLine();

        Customer customer = new Customer();
        customer.setName(name);
        customer.setAge(age);
        customer.setPhoneNumber(phone);
        customer.setEmail(email);
        customer.setAddress(address);

        customerService.addCustomer(customer);
    }

    private static void viewCustomers() {
        customerService.getAllCustomers().forEach(System.out::println);
    }

    private static void addCar() {
        System.out.print("Enter Brand: ");
        String brand = scanner.nextLine();

        System.out.print("Enter Model: ");
        String model = scanner.nextLine();

        System.out.print("Enter Type (SUV/Sedan/etc): ");
        String type = scanner.nextLine();

        System.out.print("Enter Price Per Day: ");
        BigDecimal price = scanner.nextBigDecimal();
        scanner.nextLine();

        Car car = new Car();
        car.setBrand(brand);
        car.setModel(model);
        car.setType(type);
        car.setPricePerDay(price);
        car.setAvailabilityStatus("AVAILABLE");

        carService.addCar(car);
    }

    private static void viewCars() {
        carService.getAllCars().forEach(System.out::println);
    }

    private static void bookCar() {
        System.out.print("Enter Customer ID: ");
        int customerId = scanner.nextInt();

        System.out.print("Enter Car ID: ");
        int carId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Start Date (YYYY-MM-DD): ");
        LocalDate startDate = LocalDate.parse(scanner.nextLine());

        System.out.print("Enter End Date (YYYY-MM-DD): ");
        LocalDate endDate = LocalDate.parse(scanner.nextLine());

        bookingService.bookCar(customerId, carId, startDate, endDate);
    }

    private static void viewBookings() {
        bookingService.getAllBookings().forEach(System.out::println);
    }

    private static void cancelBooking() {
        System.out.print("Enter Booking ID: ");
        int bookingId = scanner.nextInt();

        System.out.print("Enter Car ID to make it available again: ");
        int carId = scanner.nextInt();

        bookingService.cancelBooking(bookingId, carId);
    }
}