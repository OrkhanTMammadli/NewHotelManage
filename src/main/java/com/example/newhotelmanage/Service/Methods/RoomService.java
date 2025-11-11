package com.example.newhotelmanage.Service.Methods;


import com.example.newhotelmanage.DTO.Request.RoomRequest;
import com.example.newhotelmanage.DTO.Response.RoomResponse;
import com.example.newhotelmanage.Exception.RoomAlreadyExistsException;
import com.example.newhotelmanage.Exception.RoomNotFoundException;
import org.springframework.stereotype.Service;

@Service
public interface RoomService {
    RoomResponse addRoom(RoomRequest roomRequest) throws RoomAlreadyExistsException;
    RoomResponse getRoomById(Long id) throws RoomNotFoundException;
    RoomResponse updateRoom(Long id, RoomRequest roomRequest) throws RoomNotFoundException;
    void deleteRoom(Long id) throws RoomNotFoundException;
    RoomResponse getAllRoom();

}
