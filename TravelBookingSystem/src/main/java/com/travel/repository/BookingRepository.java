package com.travel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.travel.model.Booking;

public interface BookingRepository extends JpaRepository<Booking, Integer> {}
