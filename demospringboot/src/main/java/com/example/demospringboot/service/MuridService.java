package com.example.demospringboot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demospringboot.entity.Murid;
import com.example.demospringboot.repository.MuridRepository;

@Service
public class MuridService {

    private final MuridRepository muridRepository;

    public MuridService(MuridRepository muridRepository) {
        this.muridRepository = muridRepository;
    }

    public List<Murid> findAll() {
        return muridRepository.findAll();
    }

    public Murid findById(String id) {
        return muridRepository.findById(id).orElse(null);
    }

    public Murid save(Murid murid) {
        return muridRepository.save(murid);
    }

    public void deleteById(String id) {
        muridRepository.deleteById(id);
    }
}
