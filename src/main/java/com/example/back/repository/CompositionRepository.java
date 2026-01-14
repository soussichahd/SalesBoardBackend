package com.example.back.repository;
import com.example.back.table.Composition;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
public interface CompositionRepository extends JpaRepository<Composition, Long> {
   @Query("SELECT cat.idCaracteristique FROM Composition cat WHERE cat.idCategorie = :idCategorie")
    List<Long> findCaracteristiqueIdsByCategorieId(@Param("idCategorie") Long idCategorie);
}
