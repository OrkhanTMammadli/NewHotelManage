package com.example.newhotelmanage.Service;

import com.example.newhotelmanage.DTO.Request.GuestRequest;
import com.example.newhotelmanage.DTO.Response.GuestResponse;
import com.example.newhotelmanage.Entity.Guest;
import com.example.newhotelmanage.Exception.GuestNotFoundException;
import com.example.newhotelmanage.REPO.GuestRepo;
import com.example.newhotelmanage.Service.Methods.GuestService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GuestServiceImp implements GuestService {

    private final GuestRepo guestRepo;
    public GuestServiceImp(GuestRepo guestRepo) {
        this.guestRepo = guestRepo;
    }

    public GuestResponse addGuest(GuestRequest guestRequest)  {
        Guest guest = toEntity(guestRequest);
        guestRepo.save(guest);
        return toResponse(guest);}

        private Guest toEntity(GuestRequest guestRequest) {
        Guest guest = new Guest();
        guest.setFirstName(guestRequest.getFirstName());
        guest.setLastName(guestRequest.getLastName());
        guest.setPhone(guestRequest.getPhone());
        guest.setEmail(guestRequest.getEmail());
        return guest;}

        public GuestResponse toResponse(Guest guest) {
        GuestResponse guestResponse = new GuestResponse();
        guestResponse.setId(guest.getId());
        guestResponse.setFirstName(guest.getFirstName());
        guestResponse.setLastName(guest.getLastName());
        guestResponse.setPhone(guest.getPhone());
        guestResponse.setEmail(guest.getEmail());
        return guestResponse;}

    public GuestResponse getGuestById(Long id) {
        Guest guestNotFound = guestRepo.findById(id).orElseThrow(() -> new GuestNotFoundException("Guest not found with id: " + id));
        return toResponse(guestNotFound);
    }

    private Guest findGuestybyId (Long id) {
        return guestRepo.findById(id).orElseThrow(() -> new GuestNotFoundException("Guest not found with id: " + id));
    }

    public GuestResponse updateGuest(Long id, GuestRequest guestRequest) {
        Guest existGuest = findGuestybyId(id);
        existGuest.setFirstName(guestRequest.getFirstName());
        existGuest.setLastName(guestRequest.getLastName());
        existGuest.setPhone(guestRequest.getPhone());
        existGuest.setEmail(guestRequest.getEmail());
        Guest updatedGuest = guestRepo.save(existGuest);
        return toResponse(updatedGuest);}

    public void deleteGuest(Long id)  {
        Guest guest = findGuestybyId(id);
        guestRepo.delete(guest);
    }

    public List<GuestResponse> getAllGuest() {
        return guestRepo.findAll().stream().map(this::toResponse).toList();
    }
}
