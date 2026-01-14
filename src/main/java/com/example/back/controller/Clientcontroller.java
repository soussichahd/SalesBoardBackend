package com.example.back.controller;

import java.security.Principal;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.time.Period;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.back.repository.*;

import com.example.back.table.*;
import com.example.back.dtoclass.*;

import jakarta.transaction.Transactional;
import org.springframework.web.bind.annotation.GetMapping;




@RestController

@RequestMapping("/client")
public class Clientcontroller {
    @Autowired //pour prendre l instance qui est deja dans le containner 
    private ClientRepository myrepository ;
    
    @Autowired
    private ClientageRepository Repo_clientage;
    
    @Autowired
    private UserRepository Repo_utilisateur;
    @Autowired
      private CommandeRepository commandeRep;
               @PostMapping("/enregistrer")
            public Client enregistrer(@RequestBody Client client,  @RequestParam Long idAdmin) {
                  
                    Utilisateurs utilisateur = Repo_utilisateur.findById(idAdmin).orElseThrow();
                                
                        // Enregistrer le client 
                        Client savedClient = myrepository.save(client);
                        
                        Clientage clientage = new Clientage();
                        clientage.setUtilisateur(utilisateur);
                        clientage.setClient(savedClient);
                        clientage.setDateAjoute(LocalDate.now());//donner la date actuelle

                       
                        Repo_clientage.save(clientage); // Sauvegarder la relation dans la table clientage
                        return savedClient;
            }
         @PostMapping("/getlisteclient1")
         //pour obtenir la liste depuis id d admin
         public List<Client> getlisteclient1(@RequestBody  Long id_admin) {
        
        List<Clientage>liste=Repo_clientage.findByUtilisateurId(id_admin);
         List<Client> resultat = new ArrayList<>();
        for (Clientage clientage : liste) {
              resultat.add(clientage.getClient());
          }
             return resultat;
         }

         @PostMapping("/supprimer")
         @Transactional //c est pour dire toutes les opérations de base de données à l'intérieur de cette méthode seront traitées comme une seule unité de travail.
        //pour supp un client depuis son id
         public void supprimer(@RequestBody Long id_client) {
           
          Repo_clientage.deleteByClient_Id(id_client);
             myrepository.deleteById(id_client);
           
         }
         @PostMapping("/getlisteclient2")
         //pour obtenir la liste des client depuis  le nom ou l email
         public List<Client> getListeClientAvecRecherche(@RequestBody Map<String, String> data) {
             Long idUser = Long.parseLong(data.get("id_user"));
             String valeurRecherche = data.get("valeur_recherche");
         
             List<Client> liste = getlisteclient1(idUser); //la liste suivant l id_user
         
             
             return liste.stream()
                 .filter((client) ->
                     client.getNom().toLowerCase().contains(valeurRecherche.toLowerCase()) ||
                     client.getEmail().toLowerCase().contains(valeurRecherche.toLowerCase()))
                 .toList();
         }
         @PostMapping("/modifier")
         //pour modifier un client
         public String modifier(@RequestBody Client c) {
            Long id=c.getId();
            Optional<Client> liste=myrepository.findById(id);
            if (liste.isPresent()) {
            
                Client client = liste.get();
                client.setNom(c.getNom());
                client.setAdresse(c.getAdresse());
                client.setCivilite(c.getCivilite());
                client.setDateNaissance(c.getDateNaissance());
                client.setDescription(c.getDescription());
                client.setEmail(c.getEmail());
                client.setFax(c.getFax());
                client.setPays(c.getPays());
                client.setTelephone(c.getTelephone());
                myrepository.save(client);
                    return "Client modifier evec succees le id"+c.getId();
            }
          else  return "Erreur de modification id:"+c.getId(); 
           
         }
         
        
    @GetMapping("/getclientdto")
    public ClientDTO getclientinfo(@RequestParam("id_client") Long id_client) {
             


        Client c=myrepository.findById(id_client).get();
       
        Clientage ca=Repo_clientage.findByClient(c).get(0);
       
        int age = Period.between(c.getDateNaissance(), LocalDate.now()).getYears();

        int periode = Period.between(ca.getDateAjoute(), LocalDate.now()).getMonths();
         List<Commande> liste =commandeRep.findByIdClient(id_client);
         ClientDTO info=new ClientDTO(c,age,periode,liste);
     return info;

    }
    
    @GetMapping("/getclientrecent")
    public List<ClientDTO> getclientrecent(@RequestParam Long id_admin) {
        List<Clientage> listeclientage=Repo_clientage.findByUtilisateurId(id_admin);
        List<ClientDTO> resultat=new ArrayList<ClientDTO>();
        for(Clientage c:listeclientage){
           ClientDTO dto=getclientinfo(c.getClient().getId());
           resultat.add(dto);

        }
        return resultat;
    }
    

}
