package com.example.back.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.back.table.Produit_valeur;

import jakarta.transaction.Transactional;

public interface Produit_valeurRepository extends JpaRepository<Produit_valeur, Long>{
    List<Produit_valeur> findByIdProduit(Long idProduit);

     @Modifying
    @Query("DELETE FROM Produit_valeur pv WHERE pv.idProduit = :idProduit")
    int deleteByIdProduit(@Param("idProduit") Long idProduit);//supprimer en utilisant id du produit
}
