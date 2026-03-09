package com.hotel.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hotel.management.model.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    
}
