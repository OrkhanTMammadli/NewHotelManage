package com.example.newhotelmanage.DTO.Response;


import lombok.Data;

@Data
public class GuestResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;

}
