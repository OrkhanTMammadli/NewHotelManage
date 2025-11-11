package com.example.newhotelmanage.REPO;

import com.example.newhotelmanage.Entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoomRepo extends JpaRepository<Room, Long> {
    Optional<Room> findById(Long id);
}
