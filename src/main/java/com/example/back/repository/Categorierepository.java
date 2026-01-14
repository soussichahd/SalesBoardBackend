package com.example.back.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.back.table.Categorie;

public interface Categorierepository extends JpaRepository<Categorie, Long> {
    
           Categorie findByNom(String nom); 

}
