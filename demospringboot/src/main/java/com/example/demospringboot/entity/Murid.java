package com.example.demospringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "murid")
public class Murid extends Person {

    private String alamat;

    public Murid() {
        super();
        this.setRole("Murid");
    }

    public Murid(String nama, String alamat) {
        super();
        this.setNama(nama);
        this.setRole("Murid");
        this.alamat = alamat;
    }

    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }

    @Override
    public String getRole() {
        return "Murid";
    }
}
