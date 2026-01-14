package com.example.back.repository;



import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.back.table.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {
    
  
}