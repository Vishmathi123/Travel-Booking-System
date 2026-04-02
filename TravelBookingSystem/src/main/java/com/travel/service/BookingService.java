package com.travel.service;

import java.util.List;
import com.travel.model.Booking;

public interface BookingService {
void saveBooking(Booking booking);
List<Booking> getAllBookings();
Booking getBookingById(int id);
void deleteBooking(int id);
}
