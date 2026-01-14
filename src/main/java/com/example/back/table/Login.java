package com.example.back.table;

public class Login {
    private String email;
    private String pass;

    // Constructeur par défaut (obligatoire pour Spring)
    public Login() {}

    // Constructeur avec paramètres
    public Login(String email, String pass) {
        this.email = email;
        this.pass = pass;
    }

    // Getters
    public String getEmail() {
        return email;
    }

    public String getpass() {
        return pass;
    }

    // Setters
    public void setEmail(String email) {
        this.email = email;
    }

    public void setpass(String pass) {
        this.pass = pass;
    }
}

