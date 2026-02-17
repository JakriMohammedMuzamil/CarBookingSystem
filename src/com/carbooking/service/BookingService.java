package com.carbooking.service;

import com.carbooking.model.Booking;
import com.carbooking.model.Car;
import com.carbooking.model.Customer;
import com.carbooking.repository.BookingRepository;
import com.carbooking.repository.CarRepository;
import com.carbooking.repository.CustomerRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class BookingService {

    private BookingRepository bookingRepository = new BookingRepository();
    private CustomerRepository customerRepository = new CustomerRepository();
    private CarRepository carRepository = new CarRepository();

    public void bookCar(int customerId, int carId, LocalDate startDate, LocalDate endDate) {

        // Rule 1: Customer must exist
        Customer customer = customerRepository.getCustomerById(customerId);
        if (customer == null) {
            System.out.println("Customer does not exist!");
            return;
        }

        // Rule 2: Car must exist
        Car car = carRepository.getCarById(carId);
        if (car == null) {
            System.out.println("Car does not exist!");
            return;
        }

        // Rule 3: Car must be available
        if (!"AVAILABLE".equalsIgnoreCase(car.getAvailabilityStatus())) {
            System.out.println("Car is already booked!");
            return;
        }

        // Rule 4: Date validation
        if (endDate.isBefore(startDate) || endDate.isEqual(startDate)) {
            System.out.println("End date must be after start date!");
            return;
        }

        // Rule 5: Calculate total amount
        long days = ChronoUnit.DAYS.between(startDate, endDate);
        BigDecimal totalAmount = car.getPricePerDay().multiply(BigDecimal.valueOf(days));

        Booking booking = new Booking(
                customerId,
                carId,
                startDate,
                endDate,
                totalAmount,
                "BOOKED"
        );

        // Save booking
        bookingRepository.addBooking(booking);

        // Update car availability to BOOKED
        carRepository.updateAvailability(carId, "BOOKED");

        System.out.println("Car booked successfully! Total Amount: " + totalAmount);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.getAllBookings();
    }

    public List<Booking> getBookingsByCustomer(int customerId) {
        return bookingRepository.getBookingsByCustomer(customerId);
    }

    public void cancelBooking(int bookingId, int carId) {
        bookingRepository.cancelBooking(bookingId);
        carRepository.updateAvailability(carId, "AVAILABLE");
        System.out.println("Booking cancelled successfully!");
    }
}