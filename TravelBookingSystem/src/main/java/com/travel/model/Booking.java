package com.travel.model;

import javax.persistence.*;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "booking")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bookingId;

    @Column(name = "customer_name", nullable = false)
    private String customerName;

    @Column(name = "destination", nullable = false)
    private String destination;

    // ✅ IMPORTANT (fixes date error)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "travel_date", nullable = false)
    private LocalDate travelDate;

    @Column(name = "package_price", nullable = false)
    private double packagePrice;

    // 🔹 Default Constructor
    public Booking() {
    }

    // 🔹 Parameterized Constructor
    public Booking(String customerName, String destination, LocalDate travelDate, double packagePrice) {
        this.customerName = customerName;
        this.destination = destination;
        this.travelDate = travelDate;
        this.packagePrice = packagePrice;
    }

    // 🔹 Getters and Setters

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public LocalDate getTravelDate() {
        return travelDate;
    }

    public void setTravelDate(LocalDate travelDate) {
        this.travelDate = travelDate;
    }

    public double getPackagePrice() {
        return packagePrice;
    }

    public void setPackagePrice(double packagePrice) {
        this.packagePrice = packagePrice;
    }
}