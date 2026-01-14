package com.example.back.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.example.back.repository.UserRepository;
import com.example.back.table.Utilisateurs;
import com.example.back.table.Login;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000") // autorise React frontend
public class AuthController {

    @Autowired
    private UserRepository utilisateurRepository;

    private PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Login login) {
        Optional<Utilisateurs> userOptional = utilisateurRepository.findByEmail(login.getEmail());

        if (userOptional.isPresent()) {
            Utilisateurs user = userOptional.get();
            // Vérifie le mot de passe hashé
            if (passwordEncoder.matches(login.getpass(), user.getPass())) {
                return ResponseEntity.ok("Login réussi !");
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Mot de passe incorrect");
            }
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Utilisateur non trouvé");
        }
    }

    @PostMapping("/informationuser")//cette methode donne les information sur un utilisateur 
     public ResponseEntity<?> information(@RequestBody Login login) {
        Utilisateurs user = utilisateurRepository.findByEmail(login.getEmail()).get();

        
        return ResponseEntity.ok(user);
    



     }





}
