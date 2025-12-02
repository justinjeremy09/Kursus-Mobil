package com.example.demospringboot.service;

import com.example.demospringboot.entity.Mobil;
import com.example.demospringboot.repository.MobilRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MobilService {

    private final MobilRepository mobilRepository;

    public MobilService(MobilRepository mobilRepository) {
        this.mobilRepository = mobilRepository;
    }

    public List<Mobil> findAll() {
        return mobilRepository.findAll();
    }

    public Mobil findById(String platNomor) {
        return mobilRepository.findById(platNomor).orElse(null);
    }

    public void save(Mobil mobil) {
        mobilRepository.save(mobil);
    }

    public void deleteById(String platNomor) {
        mobilRepository.deleteById(platNomor);
    }
}
