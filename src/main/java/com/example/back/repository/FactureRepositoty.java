package com.example.back.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.back.table.Facture;

public interface FactureRepositoty  extends JpaRepository<Facture, Long>{
    List<Facture> findByIdCreateur(Long idCreateur);
}
