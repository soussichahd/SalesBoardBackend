package com.example.back.repository;

import com.example.back.table.Produits;

import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
public interface ProduitRepository extends JpaRepository<Produits, Long> {
    Optional<Produits> findByReference(String reference);
    List<Produits> findByIdUtilisateur(Long idUtilisateur);
      
    @Modifying
   
    @Query("DELETE FROM Produits  p WHERE p.id = :id")
    int deleteByIdProd(@Param("id") Long id);

    List<Produits> findByReferenceStartingWithAndIdUtilisateur(String reference, Long idUtilisateur);

}