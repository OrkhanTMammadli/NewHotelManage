package com.example.newhotelmanage.DTO.Response;

import lombok.Data;

@Data
public class RoomResponse {
    private Long id;
    private String roomNumber;
    private String Type;
    private double pricePerNight;
    private boolean isAvailable;

}
