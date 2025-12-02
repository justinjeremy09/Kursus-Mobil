package com.example.demospringboot.entity;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Mobil {

    @Id
    private String platNomor;

    private String merk;

    public Mobil() {}

    public Mobil(String platNomor, String merk) {
        this.platNomor = platNomor;
        this.merk = merk;
    }

    public String getPlatNomor() {
        return platNomor;
    }

    public void setPlatNomor(String platNomor) {
        this.platNomor = platNomor;
    }

    public String getMerk() {
        return merk;
    }

    public void setMerk(String merk) {
        this.merk = merk;
    }

    public abstract String getJenis();
}
