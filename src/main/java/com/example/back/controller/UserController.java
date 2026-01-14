package com.example.back.controller;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.back.repository.UserRepository;
import com.example.back.table.Utilisateurs;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;



@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/users")
public class UserController {
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

@Autowired // pour prendre l instance de userepository creer dans le conteneur
private UserRepository myrepository;

//la methode pour enregistrer en utilisant le repository
@CrossOrigin(origins = "http://localhost:3000")
@PostMapping("/save")
public Utilisateurs enregistrer(@RequestBody Utilisateurs user) {
   
    String passChiffre = passwordEncoder.encode(user.getPass());
        user.setPass(passChiffre);
    return myrepository.save(user);
}

@PostMapping("/getlisteEmployee")
public List<Utilisateurs> getlisteEmployee(@RequestBody String societe) {
   societe = societe.trim().replaceAll("^\"|\"$", "");//car Spring te donne "hfeyd" au lieu de hfeyd si tu envoies une chaîne JSON brute.
    List<Utilisateurs> table=myrepository.findBySociete(societe);

    Iterator<Utilisateurs> iterator = table.iterator();
    while (iterator.hasNext()) {
        Utilisateurs u = iterator.next();
        if (u.getRole().equals("Admin")) {
            iterator.remove();//on remove l admin depuis  la table des employee 
        }
    }
return table;}

            //retourne la liste des employee en utilisant le nom ou email de employee
            @PostMapping("/getlisteEmployee2")
            public List<Utilisateurs> getlisteEmployee2(   @RequestParam String societe,@RequestBody String valeurRecherche) {
                //valeurRecherche il peut tre le nom ou email de l utilisateur
                List<Utilisateurs>liste=getlisteEmployee(societe);
            return liste.stream()
                            .filter((user) ->
                                user.getNom().toLowerCase().contains(valeurRecherche.toLowerCase().replaceAll("^\"|\"$", "")) ||
                                user.getEmail().toLowerCase().contains(valeurRecherche.toLowerCase().replaceAll("^\"|\"$", "")))
                            .toList();
                }


                @GetMapping("/IdAdmin")
                public ResponseEntity<Long> IdAdmin(@RequestParam String societe) {
                    Long id_admin=null;
                    List<Utilisateurs> liste = myrepository.findBySociete(societe);
                    for (Utilisateurs user : liste) {
                                if(user.getRole().equals("Admin")) 
                                {
                                    id_admin=user.getId();
                                    return ResponseEntity.ok(id_admin);
                                }
                            }
                return ResponseEntity.notFound().build();
                }
                  @GetMapping("/IdMag")
                public ResponseEntity<Long> IdMag(@RequestParam String societe) {
                    Long id_admin=null;
                    List<Utilisateurs> liste = myrepository.findBySociete(societe);
                    for (Utilisateurs user : liste) {
                                if(user.getRole().equals("Magasinier")) 
                                {
                                    id_admin=user.getId();
                                    return ResponseEntity.ok(id_admin);
                                }
                            }
                return ResponseEntity.notFound().build();
                }
           
                
                        @GetMapping("/changer-password")
                public ResponseEntity<String> changerMotDePasse( @RequestParam Long id, @RequestParam String ancienPass, @RequestParam String nouveauPass) {

                    Utilisateurs user = myrepository.findById(id).get();
                   
                    if (!passwordEncoder.matches(ancienPass, user.getPass())) {
                        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Ancien mot de passe incorrect");
                    }

                    user.setPass(passwordEncoder.encode(nouveauPass));
                    myrepository.save(user);

                    return ResponseEntity.ok("Mot de passe mis à jour avec succès");
                }



}