package com.travel.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.travel.model.Booking;
import com.travel.repository.BookingRepository;

@Service
public class BookingServiceImpl implements BookingService {

@Autowired
private BookingRepository repo;

public void saveBooking(Booking booking) { repo.save(booking); }

public List<Booking> getAllBookings() { return repo.findAll(); }

public Booking getBookingById(int id) { return repo.findById(id).orElse(null); }

public void deleteBooking(int id) { repo.deleteById(id); }
}
