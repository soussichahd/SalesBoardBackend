package com.example.back.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.back.table.Valeur_caracteristique;

public interface Valeur_caracteristiqueRepository  extends JpaRepository<Valeur_caracteristique, Long>  {
    
    List<Valeur_caracteristique> findByCaracteristiqueId(Long idCaracteristique);//pour obtenir la liste des valeur d apres un id de caracteristique

 @Query("SELECT v FROM Valeur_caracteristique v WHERE v.caracteristique.id = :idCaracteristique AND v.valeur = :valeur")
Optional<Valeur_caracteristique> findByCarIdAndValeur(@Param("idCaracteristique") Long idCaracteristique, @Param("valeur") float valeur);

}
