package com.example.newhotelmanage.Controller;


import com.example.newhotelmanage.DTO.Request.GuestRequest;
import com.example.newhotelmanage.DTO.Response.GuestResponse;
import com.example.newhotelmanage.Service.Methods.GuestService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/guest")
@RestController
@AllArgsConstructor
public class GuestController {
    private final GuestService guestService;

    @Operation (summary = "New guest adding", description = "Add new guest to the database")
    @PostMapping("/add")
    public ResponseEntity<GuestResponse> addGuest(@RequestBody @Valid GuestRequest guestRequest) {
        GuestResponse guestResponse = guestService.addGuest(guestRequest);
        return new ResponseEntity<>(guestResponse, HttpStatus.CREATED);
    }
    @Operation (summary = "Get all guests", description = "Get all guests from the database")
    @GetMapping("/getAll")
    public ResponseEntity<List<GuestResponse>> getAllGuest() {
        List<GuestResponse> guestResponse = guestService.getAllGuest();
        return new ResponseEntity<>(guestResponse, HttpStatus.FOUND);
    }
    @Operation (summary = "Update guest", description = "Update guest in the database")
    @PutMapping("/update/{id}")
    public ResponseEntity<GuestResponse> updateGuest(@PathVariable Long id, @RequestBody @Valid GuestRequest guestRequest) {
        GuestResponse guestResponse = guestService.updateGuest(id, guestRequest);
        return new ResponseEntity<>(guestResponse, HttpStatus.ACCEPTED);
    }
    @Operation (summary = "Get guest by id", description = "Get guest by id from the database")
    @GetMapping("/get/{id}")
    public ResponseEntity<GuestResponse> getGuestById(@PathVariable Long id) {
        GuestResponse guestResponse = guestService.getGuestById(id);
        return new ResponseEntity<>(guestResponse, HttpStatus.FOUND);
    }
    @Operation (summary = "Delete guest", description = "Delete guest from the database")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteGuest(@PathVariable Long id) {
        guestService.deleteGuest(id);
        return new ResponseEntity<>("Guest deleted", HttpStatus.OK);
    }
}