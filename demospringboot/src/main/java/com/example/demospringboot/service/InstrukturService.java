package com.example.demospringboot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demospringboot.entity.Instruktur;
import com.example.demospringboot.repository.InstrukturRepository;

@Service
public class InstrukturService {

    private final InstrukturRepository instrukturRepo;

    public InstrukturService(InstrukturRepository instrukturRepo) {
        this.instrukturRepo = instrukturRepo;
    }

    public List<Instruktur> findAll() {
        return instrukturRepo.findAll();
    }

    public Instruktur findById(String id) {
        return instrukturRepo.findById(id).orElse(null);
    }

    public Instruktur save(Instruktur instruktur) {
        return instrukturRepo.save(instruktur);
    }

    public void deleteById(String id) {
        instrukturRepo.deleteById(id);
    }

    public Instruktur findByUsername(String username) {
        return instrukturRepo.findByUsername(username);
    }
}
