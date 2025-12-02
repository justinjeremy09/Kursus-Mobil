package com.example.demospringboot.service;

import com.example.demospringboot.entity.Matic;
import com.example.demospringboot.repository.MaticRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MaticService {

    private final MaticRepository maticRepository;

    public MaticService(MaticRepository maticRepository) {
        this.maticRepository = maticRepository;
    }

    public List<Matic> findAll() {
        return maticRepository.findAll();
    }

    public Matic findById(String id) {
        return maticRepository.findById(id).orElse(null);
    }

    public void save(Matic matic) {
        maticRepository.save(matic);
    }

    public void deleteById(String id) {
        maticRepository.deleteById(id);
    }
}
