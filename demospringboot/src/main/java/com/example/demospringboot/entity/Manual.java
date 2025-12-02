package com.example.demospringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "manual")
public class Manual extends Mobil {

    private String jenisKopling;
    private Integer jumlahGigi;

    public Manual() {}

    public Manual(String platNomor, String merk, String jenisKopling, Integer jumlahGigi) {
        super(platNomor, merk);
        this.jenisKopling = jenisKopling;
        this.jumlahGigi = jumlahGigi;
    }

    public String getJenisKopling() {
        return jenisKopling;
    }

    public void setJenisKopling(String jenisKopling) {
        this.jenisKopling = jenisKopling;
    }

    public Integer getJumlahGigi() {
        return jumlahGigi;
    }

    public void setJumlahGigi(Integer jumlahGigi) {
        this.jumlahGigi = jumlahGigi;
    }

    @Override
    public String getJenis() {
        return "Manual";
    }
}
