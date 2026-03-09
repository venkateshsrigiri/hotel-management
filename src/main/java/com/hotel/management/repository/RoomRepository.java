package com.hotel.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hotel.management.model.Room;
@Repository
public interface RoomRepository extends  JpaRepository<Room, Long> {
    
}
