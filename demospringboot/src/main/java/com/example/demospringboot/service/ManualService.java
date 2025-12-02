package com.example.demospringboot.service;

import com.example.demospringboot.entity.Manual;
import com.example.demospringboot.repository.ManualRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ManualService {

    private final ManualRepository manualRepository;

    public ManualService(ManualRepository manualRepository) {
        this.manualRepository = manualRepository;
    }

    public List<Manual> findAll() {
        return manualRepository.findAll();
    }

    public Manual findById(String id) {
        return manualRepository.findById(id).orElse(null);
    }

    public void save(Manual manual) {
        manualRepository.save(manual);
    }

    public void deleteById(String id) {
        manualRepository.deleteById(id);
    }
}
