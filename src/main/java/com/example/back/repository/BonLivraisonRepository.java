package com.example.back.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.back.table.BonLivraison;



public interface BonLivraisonRepository extends JpaRepository<BonLivraison, Long> {
      List<BonLivraison> findByIdCreateur(Long idCreateur);
}
