package com.hotel.management.model;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(
    name="rooms",
    uniqueConstraints=@UniqueConstraint(name="uk_room_number",columnNames = "room_number")

)
public class Room {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(name = "room_number",nullable = false)
    private String roomNumber;

    @Enumerated(EnumType.STRING)
    @Column(name="room_type",nullable=false)
    private RoomType roomType;

    @Column(name="price",nullable = false)
    private int price;


    @Enumerated(EnumType.STRING)
    @Column(name="status",nullable = false)

    private RoomStatus status = RoomStatus.AVAILABLE;
    



    
}
