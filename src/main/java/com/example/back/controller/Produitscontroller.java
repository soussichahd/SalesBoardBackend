package com.example.back.controller;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.ZoneId;
import java.util.*;

import java.util.stream.Collectors;

import org.apache.tomcat.util.http.parser.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.server.ResponseStatusException;

import com.example.back.dtoclass.*;
import com.example.back.repository.*;

import com.example.back.table.*;


import jakarta.transaction.Transactional;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;






@RestController

@RequestMapping("/product")
public class Produitscontroller {
      @Autowired //pour prendre l instance qui est deja dans le containner 
    private ProduitRepository myrepository ;
    @Autowired
    private Categorierepository CategoRepository;
    @Autowired
    private CaracteristiqueRepository CaracRepository;
    @Autowired
    private CompositionRepository CompRepository;

    @Autowired
   private  Valeur_caracteristiqueRepository ValeurRepository;
   @Autowired
   private  Produit_valeurRepository ProduitValeurRepository;
    @Autowired
   private UserRepository Userrepository;
     @Autowired
   private MouvementRepository MoveRepository;


           @GetMapping("/getcategorie")
           public List<Categorie> Getcategorie() {
               return CategoRepository.findAll();
           }
           //cette methode elle renvoy une liste de caracteristique en utilisant id d une categorie
           @PostMapping("/getcaracteristique")
           public List<Caracteristique> GetCaracteristique(@RequestBody Long idCategorie) {
               //on recupere la liste des id_caracteristique pour id donner 
               List<Long> caracteristiqueIds = CompRepository.findCaracteristiqueIdsByCategorieId(idCategorie);
       
               if(caracteristiqueIds.isEmpty()) {
                   return List.of(); // retourne une liste vide si rien trouvé
               }
              //on recuperer les carac avec ses id
               List<Caracteristique> caracteristiques = CaracRepository.findByIdIn(caracteristiqueIds);
       
               return caracteristiques;
           }
         @PostMapping("/getvaleur")
         public List<Valeur_caracteristique> GetValeur(@RequestBody Long id_caracteristique) {
              
             return  ValeurRepository.findByCaracteristiqueId(id_caracteristique);
           
         }
         

         @PostMapping("/enregistrer")
         @Transactional //Cela signifie que soit tout réussit, soit tout est annulé
         //tabValue un tableau qui contient les id des valeur pour les stocker dans la table produit_valeur
         //en envoy une comfirmation d ajout de produit comme retourn
       public ResponseEntity<String> enregistrer(@RequestBody EnregistrerProduit information) {

        Produits prod = information.getProd();
        List<Long> tabValue = information.getTabValue();
                 Categorie categorie = null;//pour stocker la categorie choisie 

                    if (prod.getCategorie().getId() != null) {
                        categorie = CategoRepository.findById(prod.getCategorie().getId()).orElse(null);//orElse(null ) on l utilise pour recuperer la valeur qui est dan optional retourner par la methode
                    }
                    prod.setCategorie(categorie);//on vas utiliser id de la categorie passer pour enregistrer la categorie tous dans la categorie du tableau
                   

                    Produits ProduitEnregistrer = myrepository.save(prod);   myrepository.save(prod);

          // Pour chaque ID de valeur, créer une liaison dans la table produit_valeur
    for (Long val : tabValue) {
        Produit_valeur liaison= new Produit_valeur(ProduitEnregistrer.getId(),val);
        ProduitValeurRepository.save(liaison);
    }

  return ResponseEntity.ok("Produit et valeurs enregistrés avec succès");
            }

                            @PostMapping("/getliste")
                    public List<InfoProduitdetail> getliste(@RequestBody Long id_user) {
                        List<Produits> produits = myrepository.findByIdUtilisateur(id_user);
                        List<InfoProduitdetail> listeDto = new ArrayList<>();

                        for (Produits p : produits) {
                            InfoProduitdetail dto = new InfoProduitdetail();
                            dto.setId(p.getId());
                            dto.setDesignation(p.getDesignation());
                            dto.setDescription(p.getDescription());
                            dto.setReference(p.getReference());
                            dto.setImageChemin(p.getImageChemin());
                            dto.setPrixHt(p.getPrixHt());
                            dto.setPrixTtc(p.getPrixTtc());
                            dto.setQuantitestock(p.getQuantitestock());
   
                            if (p.getCategorie() != null) {
                                dto.setNomCategorie(p.getCategorie());
                            }

                            List<Produit_valeur> liaisons = ProduitValeurRepository.findByIdProduit(p.getId());
                            List<CaracteristiqueVal> listCaracs = new ArrayList<>();

                            for (Produit_valeur pv : liaisons) {
                                Valeur_caracteristique valeur = ValeurRepository.findById(pv.getIdValeur()).orElse(null);
                                if (valeur != null &&  valeur.getCaracteristique() != null) {
                                    String nomCarac = valeur.getCaracteristique().getNom();
                                    listCaracs.add(new CaracteristiqueVal(nomCarac,valeur.getValeur(),valeur.getId(),valeur.getCaracteristique().getId()));
                                }
                            }

                            dto.setCaracteristiques(listCaracs);
                            listeDto.add(dto);
                        }

                        return listeDto;
                    }

                                

            @PostMapping("/supprimer")
            @Transactional
            public String supprimer(@RequestBody Long id) {
               
                int delectedrelation=ProduitValeurRepository.deleteByIdProduit(id);
                int deletedprod = myrepository.deleteByIdProd(id);
               
                if (deletedprod > 0 && delectedrelation >0) {
                    return "Produit supprimé avec succès";
                } else {
                    return "Aucun produit trouvé avec cette référence";
                }

            }
                        
                @PostMapping("getlisteref")
                public List<Produits> getlisteref(@RequestBody Map<String, Object> params)  {
                    String reference = (String) params.get("reference");
                    Long idUtilisateur = Long.valueOf(params.get("idUtilisateur").toString());

                    return myrepository.findByReferenceStartingWithAndIdUtilisateur(reference, idUtilisateur);
                }


            
            @PostMapping("/modifier")

            public ResponseEntity<String> modifierProduit(@RequestBody  Produits information) {
                Optional<Produits> liste = myrepository.findById(information.getId());

                if (liste.isPresent()) {
                    Produits produit = liste.get();
                    Categorie categorie = null;
                    if (information.getCategorie() != null && information.getCategorie().getId() != null) {
                    
                        categorie = CategoRepository.findById(information.getCategorie().getId()).orElse(null);
                    }

                    produit.setCategorie(categorie);  // affecter la nouvelle catégorie


                    produit.setDesignation(information.getDesignation());
                    produit.setDescription(information.getDescription());
                    produit.setReference(information.getReference());
                    produit.setImageChemin(information.getImageChemin());
                    produit.setPrixHt(information.getPrixHt());
                    produit.setPrixTtc(information.getPrixTtc());
                    produit.setQuantitestock(information.getQuantitestock());

                    myrepository.save(produit);
                return ResponseEntity.ok("Produit mis à jour avec succès.");
                } else {
                    return ResponseEntity.status(HttpStatus.NOT_FOUND)
                            .body("Produit non trouvé avec l'id : " + information.getId());
                }
            
            }


            @PostMapping("/modifier_liaison")
            public ResponseEntity<String> modifierLiaison(@RequestBody List<Tablemodifier> information, @RequestParam("idProduit") Long idProduit) {
                    
                    List<Long> tabIdval = new ArrayList<>(); 
                        for(Tablemodifier v:information)
                    {  var idCaracteristique=v.getidCar();
                        var valeur=v.getvaleur();
                        Optional<Valeur_caracteristique> optVal = ValeurRepository.findByCarIdAndValeur(idCaracteristique, valeur);

                                if (optVal.isPresent()) {
                                    tabIdval.add(optVal.get().getId());
                                } else {
                                    System.out.println("Valeur non trouvée pour caractéristique " + idCaracteristique + " et valeur " + valeur);
                                }
                        
                        }
                        List<Produit_valeur> optPv = ProduitValeurRepository.findByIdProduit(idProduit);
                        for (int i = 0; i < optPv.size() && i < tabIdval.size(); i++) {
                            Produit_valeur opt = optPv.get(i);
                            opt.setIdValeur(tabIdval.get(i));
                            ProduitValeurRepository.save(opt); //on le sauvegarde
                        }

                        
                    return ResponseEntity.ok("Produit mis à jour avec succès.");
                
            
            }
             //cette methode elle retourn la liste fdes produit en utilisant l id_magasinier
            @PostMapping("/getstock")
            public  List<InfoProduitdetail> getstock(@RequestBody Long id_mag) {
                //on vas chercher l id de  l admin de ce magasignier car c est lui qui a ajouter les produit par son id
                
                 String societe;
                 Utilisateurs magasinier= Userrepository.findById(id_mag).get();
                 societe=magasinier.getSociete();
                 List<Utilisateurs> group=Userrepository.findBySociete(societe);
                    
                      for (Utilisateurs u : group) {
                            if (!u.getId().equals(id_mag) && "Admin".equals(u.getRole())) {
                                return getliste(u.getId());
                            }
    
                    }
               return getliste(id_mag);
            }
             //cette methode elle renvoy une liste de caracteristique en utilisant le nom d une categorie    
          @PostMapping("/getcar")
                public List<Caracteristique> getcar(@RequestBody String categorieName) {
                    // Ajoutez des logs pour déboguer
                    System.out.println("Recherche de catégorie: " + categorieName);
                    
                    // Supprimez les espaces et guillemets supplémentaires
                    String cleanedName = categorieName.trim().replace("\"", "");
                    
                    Categorie mycategorie = CategoRepository.findByNom(cleanedName);
                    
                    if (mycategorie == null) {
                        // Ajoutez plus d'info dans l'erreur
                        throw new ResponseStatusException(HttpStatus.NOT_FOUND, 
                            "Catégorie '" + cleanedName + "' non trouvée. Catégories disponibles: " + 
                            CategoRepository.findAll().stream().map(Categorie::getNom).collect(Collectors.toList()));
                    }
                    
                    return GetCaracteristique(mycategorie.getId());
                }
//cette methode elle retourn les valeur possibel de pression pour chaque categorie  d apres l id de magasigier 
            @PostMapping("/getpressionvalue")
            public List<PressionValue> getPressionValue(@RequestBody Long id_mag) {
                   Long id_admin=null;

                
                 String societe;
                 Utilisateurs magasinier= Userrepository.findById(id_mag).get();
                 societe=magasinier.getSociete();
                 List<Utilisateurs> group=Userrepository.findBySociete(societe);
                   for (Utilisateurs u : group) {
                            if (!u.getId().equals(id_mag) && "Admin".equals(u.getRole())) {
                               id_admin=u.getId();
                            }
    
                    }

                List<Produits> produits = myrepository.findByIdUtilisateur(id_admin);

                Map<Categorie, List<Produits>> produitsParCategorie = produits.stream().collect(Collectors.groupingBy(Produits::getCategorie));

                // Créer la liste de PressionValue à retourner
                List<PressionValue> pressionValues = new ArrayList<>();

                for (Map.Entry<Categorie, List<Produits>> entry : produitsParCategorie.entrySet()) {
                    Categorie categorie = entry.getKey();
                    List<Produits> produitsDeCategorie = entry.getValue();

                    List<Float> pressions = new ArrayList<>();
                    for (Produits p : produitsDeCategorie) {
                        // Pour chaque produit, récupérer la valeur de pression dans la table des liaisons (Produit_valeur)
                        List<Produit_valeur> liaisons = ProduitValeurRepository.findByIdProduit(p.getId());
                        for (Produit_valeur pv : liaisons) {
                            Optional<Valeur_caracteristique> optValeur = ValeurRepository.findById(pv.getIdValeur());
                            if (optValeur.isPresent()) {
                                Valeur_caracteristique valeur = optValeur.get();
                                // Vérifier que la caractéristique s'appelle "pression" (insensible à la casse)
                                if (valeur.getCaracteristique().getNom().equalsIgnoreCase("Pression nominale")) {
                                  
                                        float pression =(float)(valeur.getValeur());
                                     if (!pressions.contains(pression)) {//on verifie si la pression est deja dans la table sinon on l ajoute 
                                                    pressions.add(pression);
                                                }
                                  
                                }
                            }
                        }
                    }

                    // Si la liste des pressions est non vide, ajouter un PressionValue
                    if (!pressions.isEmpty()) {
                        float[] tableauPression = new float[pressions.size()];
                        for (int i = 0; i < pressions.size(); i++) {
                            tableauPression[i] = pressions.get(i);
                        }
                        pressionValues.add(new PressionValue(categorie, tableauPression));
                    }
                }

                return pressionValues;
            }
    @PostMapping("/getinfoprod")
    public InfoProduitdetail GetinfoProd(@RequestBody Long id_prod) {
      
         Optional<Produits> p=myrepository.findById(id_prod);//on cherche le produit par son id
          Produits myproduct=p.get();

     InfoProduitdetail dto = new InfoProduitdetail();
                            dto.setId(myproduct.getId());
                            dto.setDesignation(myproduct.getDesignation());
                            dto.setDescription(myproduct.getDescription());
                            dto.setReference(myproduct.getReference());
                            dto.setImageChemin(myproduct.getImageChemin());
                            dto.setPrixHt(myproduct.getPrixHt());
                            dto.setPrixTtc(myproduct.getPrixTtc());
                            dto.setQuantitestock(myproduct.getQuantitestock());
   
                            if (myproduct.getCategorie() != null) {
                                dto.setNomCategorie(myproduct.getCategorie());
                            }

                            List<Produit_valeur> liaisons = ProduitValeurRepository.findByIdProduit(id_prod);
                            List<CaracteristiqueVal> listCaracs = new ArrayList<>();

                            for (Produit_valeur pv : liaisons) {
                                Valeur_caracteristique valeur = ValeurRepository.findById(pv.getIdValeur()).orElse(null);
                                if (valeur != null &&  valeur.getCaracteristique() != null) {
                                    String nomCarac = valeur.getCaracteristique().getNom();
                                    listCaracs.add(new CaracteristiqueVal(nomCarac,valeur.getValeur(),valeur.getId(),valeur.getCaracteristique().getId()));
                                }}
    dto.setCaracteristiques(listCaracs);
        return dto; 
    }

   @PostMapping("/modifierstock")
   @Transactional
   public List<Mouvement> ModifierStock(@RequestBody Modifierstock information) {
       
    Mouvement mv=new Mouvement(LocalDate.now(),information.getQuantite(),information.getType(),information.getIdUser(),information.getIdprod());


     MoveRepository.save(mv);
     //on modifie la quantitestock de produit dans la table produit
      Produits prod=myrepository.findById(information.getIdprod()).get();
     if(information.getType().equalsIgnoreCase("entrer")){
       prod.setQuantitestock(prod.getQuantitestock() + information.getQuantite());

     }
       if(information.getType().equalsIgnoreCase("sortie")){
       prod.setQuantitestock(prod.getQuantitestock() - information.getQuantite());

     }
     myrepository.save(prod);
     

       
       return MoveRepository.findAll();
   }
   
@PostMapping("/getMouvement")
//la methode qui retourn les mouvement ajouter par  un magasinier
public List<Mouvement> getMouvement(@RequestBody Long id_magasinier) {
   
    
    return MoveRepository.findByIdUtilisateur(id_magasinier);
}


@PostMapping("/stats")

    public   List<Object[]> getMouvementsStatsByUser(@RequestParam("year") int year, @RequestBody Long id_mag) {
        return MoveRepository.findMouvementsStatsByYearAndUser(year, id_mag);
      
    }



    //cette methode retourn une table de pourcentage pour chaque categorie et son pourcentage de qt d entrer
    @PostMapping("/getQtTotaleE")
    @Transactional
            public Map<String, Float> GetQtTotaleEntrer(@RequestParam("year") int year, @RequestBody Long id_mag) {
                int totaleEntrer = MoveRepository.getQtTotale(year, id_mag, "entrer");
                List<Categorie> liste = CategoRepository.findAll();

                Map<String, Float> table = new HashMap<>();

                for (Categorie categorie : liste) {
                    int nbTotaleEnter = MoveRepository.TotaleQtCategorie(year, id_mag, "entrer", categorie.getId());
                    float pourcentage = (totaleEntrer == 0) ? 0 : (nbTotaleEnter * 100) / totaleEntrer;//exception de division a 0
                    table.put(categorie.getNom(), pourcentage);
                }

                return table;
            }

   //cette methode retourn une table de pourcentage pour chaque categorie et son pourcentage de qt d sortie
    @PostMapping("/getQtTotaleS")
   @Transactional
            public Map<String, Float> GetQtTotaleSortie(@RequestParam("year") int year, @RequestBody Long id_mag) {
                int totaleEntrer = MoveRepository.getQtTotale(year, id_mag, "sortie");
                List<Categorie> liste = CategoRepository.findAll();

                Map<String, Float> table = new HashMap<>();

                for (Categorie categorie : liste) {
                    int nbTotaleEnter = MoveRepository.TotaleQtCategorie(year, id_mag, "sortie", categorie.getId());
                    float pourcentage = (totaleEntrer == 0) ? 0 : (nbTotaleEnter * 100) / totaleEntrer;//exception de division a 0
                    table.put(categorie.getNom(), pourcentage);
                }

                return table;
            }    

                                @GetMapping("/getnbvente")
                public Map<String, Float> getNbVente( @RequestParam("id_mag") Long id_mag, @RequestParam("id_admin") Long id_admin,  @RequestParam("date") String dateStr) {
                    List<Mouvement> liste = MoveRepository.findByIdUtilisateur(id_mag);
                   float chiffre_affaire=0;
                   float chiffre_affaireP=0;
                   List<Produits>listeproduit=myrepository.findByIdUtilisateur(id_admin);
                    // Extraire année et mois de la date en paramètre
                    String[] parts = dateStr.split("-"); // ["2025", "06", "14"]
                    String year = parts[0];
                    String month = parts[1];

                    // Mois précédent
                    int moisInt = Integer.parseInt(month);
                    int anneeInt = Integer.parseInt(year);
                    int moisPrec = (moisInt == 1) ? 12 : moisInt - 1;
                    int anneePrec = (moisInt == 1) ? anneeInt - 1 : anneeInt;

                    float nbVenteMois = 0;
                    float nbVenteMoisPrecedent = 0;
                    int nbCmd=0;
                    int nbCmdP=0;

                    for (Mouvement m : liste) {
                        if (!"sortie".equals(m.getTypeMouvement())) continue;

                        LocalDate d = m.getDateMouvement();
                      int y = d.getYear();
                    int mth = d.getMonthValue(); // 1-12

                        if (y == anneeInt && mth == moisInt) {

                            nbVenteMois++;
                            
                             for(Produits p:listeproduit){
                            if(p.getId()==m.getIdProduit()){
                                 chiffre_affaire+=(m.getQuantite()*p.getPrixTtc());
                            }
                      } 
                        } else if (y == anneePrec && mth == moisPrec) {
                            nbVenteMoisPrecedent++;
                               for(Produits p:listeproduit){
                            if(p.getId()==m.getIdProduit()){
                                 chiffre_affaireP+=(m.getQuantite()*p.getPrixTtc());
                            }
                      } 
                        }
                    }

                    Map<String, Float> result = new HashMap<>();
                    result.put("nbVenteMois", nbVenteMois);
                    result.put("nbVenteMoisPrecedent", nbVenteMoisPrecedent);
                      result.put("chiffreaffaire", chiffre_affaire);
                       result.put("chiffreaffaireP", chiffre_affaireP);
                    return result;
                }

           @GetMapping("/getRevenu1")
            public Map<String, Float> getRevenu1(@RequestParam("id_mag") Long id_mag, @RequestParam("id_admin") Long id_admin) {
                List<Mouvement> liste = MoveRepository.findByIdUtilisateur(id_mag);
                List<Produits> listprod = myrepository.findByIdUtilisateur(id_admin);

                Map<String, Float> result = new HashMap<>();
                        LocalDate date= LocalDate.now();
                        int anneeAcctuelle = date.getYear();
                        
                for (Mouvement m : liste) {
                    if ("sortie".equals(m.getTypeMouvement()) && m.getDateMouvement() != null) {
                        float montant = 0f;
                        int mois = m.getDateMouvement().getMonthValue();
                        int annee = m.getDateMouvement().getYear();
                         if (anneeAcctuelle == annee ) {
                        String key = annee + "-" + mois; // Exemple : "2024-2"

                        for (Produits p : listprod) {
                            if (p.getId() == m.getIdProduit()) {
                                montant = m.getQuantite() * p.getPrixTtc();
                                break;
                            }
                        }

                        result.put(key, result.getOrDefault(key, 0f) + montant);}
                    }
                }

                return result;
            }
          @GetMapping("/getRevenu2")
            public Map<String, Float> getRevenu2(@RequestParam("id_mag") Long id_mag,@RequestParam("id_admin") Long id_admin ) {
                List<Mouvement> liste = MoveRepository.findByIdUtilisateur(id_mag);
                List<Produits> listprod = myrepository.findByIdUtilisateur(id_admin);
                     LocalDate date= LocalDate.now();
                        int annee = date.getYear();
                        int mois = date.getMonthValue();
                Map<String, Float> result = new HashMap<>();

                for (Mouvement m : liste) {
                    if ("sortie".equals(m.getTypeMouvement()) && m.getDateMouvement() != null) {
                        LocalDate date_mvt = m.getDateMouvement();

                        if (date_mvt.getYear() == annee && date_mvt.getMonthValue() == mois) {
                            float montant = 0f;
                            for (Produits p : listprod) {
                                if (p.getId() == m.getIdProduit()) {
                                    montant = m.getQuantite() * p.getPrixTtc();
                                    break;
                                }
                            }

                            String key = date_mvt.toString(); 
                            result.put(key, result.getOrDefault(key, 0f) + montant);
                        }
                    }
                }

                return result;
            }

               @GetMapping("/getRevenu3")
                    public Map<String, Float> getRevenu3( @RequestParam("id_mag") Long id_mag,@RequestParam("id_admin") Long id_admin) {
                        List<Mouvement> liste = MoveRepository.findByIdUtilisateur(id_mag);
                        List<Produits> listprod = myrepository.findByIdUtilisateur(id_admin);

                        Map<String, Float> result = new HashMap<>();

                        LocalDate today = LocalDate.now();
                        // Début de la semaine (lundi)
                        LocalDate startOfWeek = today.with(DayOfWeek.MONDAY);
                        // Fin de la semaine (dimanche)
                        LocalDate endOfWeek = today.with(DayOfWeek.SUNDAY);

                        for (Mouvement m : liste) {
                            if ("sortie".equals(m.getTypeMouvement()) && m.getDateMouvement() != null) {
                                LocalDate date = m.getDateMouvement();

                                // Vérifie si la date est entre lundi et dimanche de cette semaine
                                if (!date.isBefore(startOfWeek) && !date.isAfter(endOfWeek)) {
                                    float montant = 0f;
                                    for (Produits p : listprod) {
                                        if (p.getId() == m.getIdProduit()) {
                                            montant = m.getQuantite() * p.getPrixTtc();
                                            break;
                                        }
                                    }

                                    String key = date.toString(); 
                                    result.put(key, result.getOrDefault(key, 0f) + montant);
                                }
                            }
                        }

                        return result;
                    }


       
@GetMapping("/getproduittop")
public Produits getproduittop(@RequestParam  Long id_prod) {
    return myrepository.findById(id_prod).get();
}

    
}
