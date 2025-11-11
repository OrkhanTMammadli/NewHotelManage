package com.example.newhotelmanage.REPO;

import com.example.newhotelmanage.Entity.Guest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GuestRepo extends JpaRepository<Guest, Long> {
    Optional<Guest> findById(Long id);
}
