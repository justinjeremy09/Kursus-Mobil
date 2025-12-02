package com.example.demospringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "matic")
public class Matic extends Mobil {

    private String modeBerkendara;

    public Matic() {}

    public Matic(String platNomor, String merk, String modeBerkendara) {
        super(platNomor, merk);
        this.modeBerkendara = modeBerkendara;
    }

    public String getModeBerkendara() {
        return modeBerkendara;
    }

    public void setModeBerkendara(String modeBerkendara) {
        this.modeBerkendara = modeBerkendara;
    }

    @Override
    public String getJenis() {
        return "Matic";
    }
}
