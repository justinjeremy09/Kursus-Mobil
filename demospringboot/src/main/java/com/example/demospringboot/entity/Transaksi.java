package com.example.demospringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "transaksi")
public class Transaksi {

    @Id
    private String idTransaksi;

    @ManyToOne
    @JoinColumn(name = "murid_id")
    private Murid murid;

    @ManyToOne
    @JoinColumn(name = "instruktur_id")
    private Instruktur instruktur;

    @ManyToOne
    @JoinColumn(name = "mobil_id")
    private Mobil mobil;

    private String jadwal;
    private Double biaya;

    public Transaksi() {}

    public Transaksi(String idTransaksi, Murid murid, Instruktur instruktur,
                     Mobil mobil, String jadwal, Double biaya) {
        this.idTransaksi = idTransaksi;
        this.murid = murid;
        this.instruktur = instruktur;
        this.mobil = mobil;
       	this.jadwal = jadwal;
        this.biaya = biaya;
    }

    public String getIdTransaksi() {
        return idTransaksi;
    }

    public void setIdTransaksi(String idTransaksi) {
        this.idTransaksi = idTransaksi;
    }

    public Murid getMurid() {
        return murid;
    }

    public void setMurid(Murid murid) {
        this.murid = murid;
    }

    public Instruktur getInstruktur() {
        return instruktur;
    }

    public void setInstruktur(Instruktur instruktur) {
        this.instruktur = instruktur;
    }

    public Mobil getMobil() {
        return mobil;
    }

    public void setMobil(Mobil mobil) {
        this.mobil = mobil;
    }

    public String getJadwal() {
        return jadwal;
    }

    public void setJadwal(String jadwal) {
        this.jadwal = jadwal;
    }

    public Double getBiaya() {
        return biaya;
    }

    public void setBiaya(Double biaya) {
        this.biaya = biaya;
    }
}
