package com.example.demospringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "instruktur")
public class Instruktur extends Person implements Login {

    private String spesialisasi;
    private String username;
    private String password;

    public Instruktur() {
        super();
        this.setRole("Instruktur");
    }

    public Instruktur(String nama, String spesialisasi, String username, String password) {
        super();
        this.setNama(nama);
        this.setRole("Instruktur");
        this.spesialisasi = spesialisasi;
        this.username = username;
        this.password = password;
    }

    @Override
    public void login(String username, String password) {
    if (this.username.equals(username) && this.password.equals(password)) {
        System.out.println("Instruktur login berhasil!");
    } else {
        System.out.println("Login gagal!");
    }
}

    @Override
    public void logout() {
    System.out.println("Instruktur logout.");
}

    public String getSpesialisasi() { return spesialisasi; }
    public void setSpesialisasi(String spesialisasi) { this.spesialisasi = spesialisasi; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    @Override
    public String getRole() {
        return "Instruktur";
    }
}
