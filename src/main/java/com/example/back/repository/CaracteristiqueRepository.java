package com.example.back.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.back.table.Caracteristique;


public interface CaracteristiqueRepository extends JpaRepository<Caracteristique, Long>  {

    List<Caracteristique> findByIdIn(List<Long> ids);//pour recuperer une liste des carar d apres son id 
}
