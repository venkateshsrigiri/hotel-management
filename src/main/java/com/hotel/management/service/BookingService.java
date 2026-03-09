package com.hotel.management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.hotel.management.model.Booking;
import com.hotel.management.repository.BookingRepository;

@Service
public class BookingService {
    public BookingRepository bookRepo;

    public BookingService(BookingRepository bookRepo){
        this.bookRepo = bookRepo;
    }

    public Booking createBook(Booking booking){
        return bookRepo.save(booking);
    }

    public List<Booking> getAllBooking(){
        return bookRepo.findAll();
    }

    public Booking getBookingById(Long id){
        Optional<Booking> booking = bookRepo.findById(id);
        return booking.orElse(null);
    }

    public void  deleteCustomer(Long id){
        bookRepo.deleteById(id);
    }



    


    
}
