package com.example.newhotelmanage.Service.Methods;

import com.example.newhotelmanage.DTO.Request.GuestRequest;
import com.example.newhotelmanage.DTO.Response.GuestResponse;
import com.example.newhotelmanage.Exception.GuestAlreadyExistsException;
import com.example.newhotelmanage.Exception.GuestNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface GuestService {
    GuestResponse addGuest(GuestRequest guestRequest) throws GuestAlreadyExistsException;
    GuestResponse getGuestById(Long id) throws GuestNotFoundException;
    GuestResponse updateGuest(Long id, GuestRequest guestRequest) throws GuestNotFoundException;
    void deleteGuest(Long id) throws GuestNotFoundException;
    List<GuestResponse> getAllGuest();


}
