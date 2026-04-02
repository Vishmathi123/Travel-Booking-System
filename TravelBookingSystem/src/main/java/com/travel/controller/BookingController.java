package com.travel.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.travel.model.Booking;
import com.travel.service.BookingService;

@Controller
public class BookingController {

    @Autowired
    private BookingService service;

    // 🔹 Home → redirect to add page
    @GetMapping("/")
    public String home() {
        return "redirect:/add";
    }

    // 🔹 Show Add Booking Form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("booking", new Booking());
        return "add_booking";
    }

    // 🔹 Save Booking
    @PostMapping("/save")
    public String saveBooking(@ModelAttribute Booking booking) {
        service.saveBooking(booking);
        return "redirect:/view";
    }

    // 🔹 View All Bookings
    @GetMapping("/view")
    public String viewBookings(Model model) {
        List<Booking> list = service.getAllBookings();
        model.addAttribute("list", list);
        return "view_bookings";
    }

    // 🔹 Delete Booking
    @GetMapping("/delete/{id}")
    public String deleteBooking(@PathVariable("id") int id) {
        service.deleteBooking(id);
        return "redirect:/view";
    }

    // 🔹 Show Update Form
    @GetMapping("/edit/{id}")
    public String showUpdateForm(@PathVariable("id") int id, Model model) {
        Booking booking = service.getBookingById(id);
        model.addAttribute("booking", booking);
        return "update_booking";
    }

    // 🔹 Update Booking
    @PostMapping("/update")
    public String updateBooking(@ModelAttribute Booking booking) {
        service.saveBooking(booking);
        return "redirect:/view";
    }
}