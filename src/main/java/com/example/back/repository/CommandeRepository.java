package com.example.back.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.back.table.Commande;


public interface CommandeRepository extends JpaRepository<Commande, Long> {

   List<Commande> findByIdVendeur(Long idVendeur);
   List<Commande> findByIdMagasinier(Long idmagasinier);
   List<Commande> findByIdClient(Long idClient);
}
