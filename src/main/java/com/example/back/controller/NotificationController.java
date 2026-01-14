package com.example.back.controller;

import org.springframework.web.bind.annotation.*;


import com.example.back.repository.*;
import com.example.back.table.*;

import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;




@RestController
@RequestMapping("/notification")
public class NotificationController {


    @Autowired
    private UserRepository userRep;

    @Autowired
    private NotificationRepository notifRep;

    @Autowired
    private Detail_notificationRepository detailRep ;

       @Autowired
    private CommandeRepository cmdRep ;

      @Autowired
    private ProduitRepository prodRep;

    @GetMapping("/creer")
    public Notification CreerNotification(@RequestParam("societe") String societe, @RequestParam("id_commande") Long idCmd) {
        Long idAdmin = null;
        List<Utilisateurs> users = userRep.findBySociete(societe);

        for (Utilisateurs utilisateur : users) {
            if ("Admin".equals(utilisateur.getRole())) {
                idAdmin = utilisateur.getId();
                break;
            }
        }

        if (idAdmin == null) {
            throw new RuntimeException("Aucun admin trouvé pour la société : " + societe);
        }

        Notification not = new Notification(LocalDateTime.now(), "en attente", idCmd, idAdmin);
        return notifRep.save(not);
    }



    @PostMapping("/creerDetail")
    public void CreerDetail(@RequestBody Detail_Notification table) {
          
         
     detailRep.save(table);
     
    }
             //en envoye seulement les notification qui ne sont pas traiter
           @GetMapping("/getnotification")
            public List<Notification> getnotification(@RequestParam("id_admin") Long id_admin) {
                List<Notification> liste = notifRep.findByIdAdmin(id_admin);
                Iterator<Notification> i= liste.iterator();
                while (i.hasNext()) {
                    Notification n = i.next();
                    if ("traiter".equals(n.getEtat())) {
                        i.remove(); 
                    }
                }
                return liste;
            }

    
            @GetMapping("/getEmeteur")
              public Utilisateurs getemeteur(@RequestParam("id_commande") Long id_commande) {
                           Long id_mag=cmdRep.findById(id_commande).get().getidMagasinier();

                           return userRep.findById(id_mag).get();
                    }
             @GetMapping("/getNotifInfo")
              public Notification getinfo(@RequestParam("id_notification") Long id_notification) {
                         return notifRep.findById(id_notification).get();
                    }
    
                @GetMapping("/getDetailNotif")
                    public List<Detail_Notification> getDetailNotif(@RequestParam("id_notification") Long id_notification) {
                        return detailRep.findByIdNotification(id_notification);
                    }

                    @GetMapping("/ajouterProduit")
                    @Transactional
                    public ResponseEntity<String> ajouterproduit( @RequestParam("id_prod") Long id_prod, @RequestParam("id_notification") Long id_not,   @RequestParam("valeur_ajouter") float valeur) {
                        
                        Produits p = prodRep.findById(id_prod).get();
                        p.setQuantitestock(p.getQuantitestock()+valeur);
                        prodRep.save(p);
                        detailRep.deleteByIdProduitAndIdNotification(id_prod, id_not);
                        
                        List<Detail_Notification> detail = getDetailNotif(id_not);
                        if (detail.isEmpty()) {
                            Notification n = notifRep.findById(id_not).get();
                            n.setEtat("traiter");
                            notifRep.save(n);
                        }
                        
                        return ResponseEntity.ok("Produit ajouté avec succès");
                    }
    
}
