package com.example.back.repository;

import java.util.List;

import org.antlr.v4.runtime.atn.SemanticContext.AND;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.back.table.Mouvement;

public interface MouvementRepository extends JpaRepository<Mouvement, Long> {

List<Mouvement> findByIdUtilisateur(Long idUtilisateur);


//pour trouver le total d entrer et de sortie pour chaque mois d une annee passer en param et aussi l id_magasinier
@Query(value = """
    SELECT 
        MONTH(m.date_mouvement) AS mois,          
        SUM(CASE WHEN m.type_mouvement='entrer' THEN m.quantite ELSE 0 END) AS qtentrer, 
        SUM(CASE WHEN m.type_mouvement='sortie' THEN m.quantite ELSE 0 END) AS qtsortie   
    FROM mouvement m                             
    WHERE YEAR(m.date_mouvement) = :year          
      AND m.id_utilisateur = :idUtilisateur       
    GROUP BY MONTH(m.date_mouvement)             
    ORDER BY mois
    """, nativeQuery = true)
     List<Object[]> findMouvementsStatsByYearAndUser( @Param("year") int year, @Param("idUtilisateur") Long idUtilisateur);


    @Query(value = """
    SELECT COALESCE(SUM(m.quantite), 0)
    FROM mouvement m
    WHERE m.id_utilisateur = :idUtilisateur AND m.type_mouvement = :type AND YEAR(m.date_mouvement) =:year
       
    """, nativeQuery = true)
    int getQtTotale( @Param("year") int year, @Param("idUtilisateur") Long idUtilisateur, @Param("type") String type);

  @Query(value = """
        SELECT COALESCE(SUM(m.quantite), 0)
        FROM mouvement m
        JOIN produits p ON m.id_produit = p.id
        WHERE p.id_categorie= :id_cat
          AND m.id_utilisateur = :idUtilisateur
          AND YEAR(m.date_mouvement)=:year
          AND m.type_mouvement=:type
    
    """, nativeQuery = true)
    int TotaleQtCategorie( @Param("year") int year, @Param("idUtilisateur") Long idUtilisateur, @Param("type") String type, @Param("id_cat") Long id_cat);





}
