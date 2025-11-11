package com.example.newhotelmanage.DTO.Request;


import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Valid
public class RoomRequest {
    @NotBlank(message = "Room number is required")
    @Size(min = 1, max = 30, message = "Room number must be between 1 and 30 characters")
    private String roomNumber;
    @NotBlank(message = "Type is required")
    @Size(min = 5, max = 25, message = "Type must be between 5 and 15 characters")
    private String Type;
    @NotBlank(message = "Price per night is required")
    @Min(30) @Max(100)
    private double pricePerNight;
    @NotBlank(message = "Is available is required")
    private boolean isAvailable;
}
