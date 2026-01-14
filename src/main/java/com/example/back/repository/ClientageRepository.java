package com.example.back.repository;

import com.example.back.table.Clientage;
import com.example.back.table.Utilisateurs;
import com.example.back.table.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ClientageRepository extends JpaRepository<Clientage, Long> {

    List<Clientage> findByUtilisateur(Utilisateurs utilisateur);
    
    List<Clientage> findByClient(Client client);

    Optional<Clientage> findByUtilisateurAndClient(Utilisateurs utilisateur, Client client);

   List<Clientage> findByUtilisateurId(Long id);
    
    void deleteByClient_Id(Long clientId);

}
