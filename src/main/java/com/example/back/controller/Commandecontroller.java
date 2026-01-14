package com.example.back.controller;

import com.example.back.dtoclass.CommandeDTO;
import com.example.back.repository.*;

import com.example.back.table.*;

import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.util.*;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;








@RestController

@RequestMapping("/commande")
public class Commandecontroller {
      @Autowired
      private CommandeRepository commandeRep;

    @Autowired
      private Detail_commandeRepository detailRep;
     @Autowired 
      private UserRepository UserRep;
    @Autowired
     private ClientRepository clientRep;
      @Autowired 
    private ProduitRepository produitRep;

     @Autowired 
    private BonLivraisonRepository bonRep;
        @Autowired 
    private FactureRepositoty facRep;


      @PostMapping("/enregistrer")
      public Long Enregistrer(@RequestBody Commande info) {

        info.setDate_creation(LocalDate.now());
        Commande savedCommande = commandeRep.save(info);
        return savedCommande.getId(); 
      }

       @PostMapping("/enregistererdetail")
      public Detail_commande EnregistrerDetail(@RequestBody Detail_commande info) {

        return detailRep.save(info); 
      }
      //recurer la liste la liste des commande en utilisant la societe pour que la methode soit accessible pour les 3 (admin,vendeur,magasinier)
       @GetMapping("/getlistecommandeM")
       @Transactional
      public List<CommandeDTO> GetlisteM(@RequestParam("societe") String societe,@RequestParam("etat") String etat){
        Long id_vendeur=null;//l id de vendeur qui creer la commande
     List<Utilisateurs> liste = UserRep.findBySociete(societe);  
         for (Utilisateurs user : liste) {
                                if(user.getRole().equals("Vendeur")) 
                                {
                                    id_vendeur=user.getId();
                                    break;
                                }
                            }
         
            if (id_vendeur == null) {
                return new ArrayList<>(); // Aucun vendeur trouvé
            }
            
                List<Commande> listecommande = commandeRep.findByIdVendeur(id_vendeur);//recuperer le commande
                List<CommandeDTO> listeInfo = new ArrayList<>();

                for (Commande commande : listecommande) {
                   
                    Client client = clientRep.findById(commande.getIdClient()).orElse(null);
                    if (client == null) continue;

                    List<Detail_commande> details = detailRep.findByIdCommande(commande.getId());

                   
                    List<Produits> produits = new ArrayList<>();//une liste des produit pour stocker tous les produits
                    for (Detail_commande detail : details) {
                        Produits produit = produitRep.findById(detail.getIdProduit()).orElse(null);//recuprere les produit depuis l id
                        if (produit != null) {
                            produits.add(produit);
                        }
                    }

                   Utilisateurs mag=UserRep.findById(commande.getidMagasinier()).get();
                    Utilisateurs vend=UserRep.findById(commande.getidVendeur()).get();
                    CommandeDTO dto = new CommandeDTO(
                        commande.getId(),
                        commande.getDate_creation(),
                        commande.getEtat(),
                        produits.size(), //nb
                        commande.getMontant_totale(),
                        client,
                        produits,
                        details,
                        vend,
                        mag
                    );
                 switch(etat){
                   case "nonvalider":  
                    if(!commande.getEtat().equals("annuler")&& !commande.getEtat().equals("valider"))   listeInfo.add(dto);
                
                break;
                   case "valider":  
                    if(commande.getEtat().equals("valider"))   listeInfo.add(dto);
                
                break;
                    case "tout":  
                     listeInfo.add(dto);
                
                break;
                 }
                }
                return listeInfo;
            }
            
           @GetMapping("/valider")
            public ResponseEntity<String> ValiderCommande( @RequestParam("id_magasinier") Long id_mag, @RequestParam("id_commande") Long id_cmd) {
                Commande cmd=commandeRep.findById(id_cmd).get();
                 cmd.setEtat("valider");

                 cmd.setidMagasinier(id_mag);

              commandeRep.save(cmd);
           return ResponseEntity.ok("Commande est valider");
            }

              @GetMapping("/rejeter")
            public ResponseEntity<String> RejeterCommande( @RequestParam("id_magasinier") Long id_mag, @RequestParam("id_commande") Long id_cmd) {
                Commande cmd=commandeRep.findById(id_cmd).get();
                 cmd.setEtat("rejeter");
               cmd.setidMagasinier(id_mag);
               commandeRep.save(cmd);
               return ResponseEntity.ok("Commande est rejeter");
            }
             




            /********************************************************************************************************************** */
             //bonlivraison 

             


            @PostMapping("/enregistrerbon")
            public BonLivraison enregisterBon(@RequestBody BonLivraison bon) {
                
                
                return bonRep.save(bon);
            }

            /*************************************************************************************************** */
            //facture

            @PostMapping("/enregistrerfacture")
            public Facture enregistereFacture(@RequestBody Facture fac) {
                   
                return facRep.save(fac);
            }
            



    
              @GetMapping("/getnbCmd")
                public Map<String, Integer> getNbCmd( @RequestParam("id_mag") Long id_mag,  @RequestParam("date") String dateStr) {
                     int nbCmd=0;
                    int nbCmdP=0;
                     // Extraire année et mois de la date en paramètre
                    String[] parts = dateStr.split("-"); // ["2025", "06", "14"]
                    String year = parts[0];
                    String month = parts[1];

                    // Mois précédent
                    int moisInt = Integer.parseInt(month);
                    int anneeInt = Integer.parseInt(year);
                    int moisPrec = (moisInt == 1) ? 12 : moisInt - 1;
                    int anneePrec = (moisInt == 1) ? anneeInt - 1 : anneeInt;

                    List<Commande>liste=commandeRep.findByIdMagasinier(id_mag);
                    for(Commande c:liste){
                         LocalDate d = c.getDate_creation();
                      int y = d.getYear();
                      int mth = d.getMonthValue(); 

                        if (y == anneeInt && mth == moisInt) {
                            nbCmd++;
                        } else if (y == anneePrec && mth == moisPrec) {
                            nbCmdP++;
                        }
                       

                    }
           
                    Map<String, Integer> result = new HashMap<>();
                    result.put("nbCommande", nbCmd);
                    result.put("nbCommandeP", nbCmdP);

                    return result;





}

        @GetMapping("/getlisteLivraison")
        public List<BonLivraison> getListeLivraison(@RequestParam("societe") String societe) {
                            
                        Long id_mag=null;
                        List<Utilisateurs>liste=UserRep.findBySociete(societe);
                            for (Utilisateurs user : liste) {
                                                        if(user.getRole().equals("Magasinier")) 
                                                        {
                                                            id_mag=user.getId();
                                                        
                                                        }
                                                    }
                                if (id_mag == null) {
                                // Retourner une liste vide ou lever une exception selon ton besoin
                                return new ArrayList<>();}

                            return bonRep.findByIdCreateur(id_mag);
                        }

       
      @GetMapping("/getlisteFacture")
        public List<Facture> getListeFacture(@RequestParam("societe") String societe) {
                            
                        Long id_mag=null;
                        List<Utilisateurs>liste=UserRep.findBySociete(societe);
                            for (Utilisateurs user : liste) {
                                                        if(user.getRole().equals("Magasinier")) 
                                                        {
                                                            id_mag=user.getId();
                                                        
                                                        }
                                                    }
                                if (id_mag == null) {
                                // Retourner une liste vide ou lever une exception selon ton besoin
                                return new ArrayList<>();}

                            return facRep.findByIdCreateur(id_mag);
                        }

       


                 @PostMapping("/getinfoprodcmd")

                    public   Map<String, Float>getProduitCmd(@RequestBody Long id_prod) {
                          List<Detail_commande>liste =detailRep.findByIdProduit(id_prod);
                          float nbcmd=liste.size();
                          float  revenu=0;
                          Produits prod=produitRep.findById(id_prod).get();
                          for(Detail_commande det:liste){
                            revenu=revenu+(det.getQuantite()*prod.getPrixTtc());
                          }

                    Map<String, Float> result = new HashMap<>();
                    result.put("nbcmd", nbcmd);
                    result.put("revenu", revenu);
                  return result;
                    }

                    @GetMapping("/annulerCommande")
                    public Commande annulercmd(@RequestParam Long idcmd) {
                        Commande c=commandeRep.findById(idcmd).get();
                        c.setEtat("annuler");
                       return  commandeRep.save(c);

                    }
                    

}