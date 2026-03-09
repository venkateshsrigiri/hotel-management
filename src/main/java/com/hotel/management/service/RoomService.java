package com.hotel.management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hotel.management.model.Room;
import com.hotel.management.repository.RoomRepository;
@Service
public class RoomService {
    public RoomRepository roomRepo;

    public RoomService(RoomRepository roomRepo){
        this.roomRepo = roomRepo;
    }

    public Room createRoom(Room room){
        return roomRepo.save(room);
    }

    public List<Room> getAllRooms(){
        return roomRepo.findAll();
    }

    public Room getRoomById(Long id){
        return roomRepo.findById(id).orElse(null);
    }

    public void deleteRoom(Long id){
        roomRepo.deleteById(id);
        
    }


    
}
