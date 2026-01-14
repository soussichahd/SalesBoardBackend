package com.example.back.repository;


import com.example.back.table.Utilisateurs;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Utilisateurs, Long> {
    Optional<Utilisateurs> findByEmail(String email);


    List<Utilisateurs> findBySociete(String societe);
    List<Utilisateurs> findFirstBySocieteAndRole(String societe, String role);
}
