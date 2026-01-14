package com.example.back.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.back.table.Detail_commande;


public interface Detail_commandeRepository extends JpaRepository<Detail_commande, Long> {
    List<Detail_commande> findByIdCommande(Long idCommande);
    List<Detail_commande> findByIdProduit(Long idProduit);
}
