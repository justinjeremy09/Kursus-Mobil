package com.example.demospringboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demospringboot.entity.Transaksi;
import com.example.demospringboot.repository.TransaksiRepository;

@Service
public class TransaksiService {

    private final TransaksiRepository repo;

    public TransaksiService(TransaksiRepository repo) {
        this.repo = repo;
    }

    public List<Transaksi> findAll() {
        return repo.findAll();
    }

    public Transaksi findById(String id) {
        if (id == null || id.trim().isEmpty()) {
            return null;
        }
        return repo.findById(id).orElse(null);
    }

    public Transaksi save(Transaksi transaksi) {
        if (transaksi == null) {
            return null;
        }
        return repo.save(transaksi);
    }

    public boolean deleteById(String id) {
        if (id == null || id.trim().isEmpty()) {
            return false;
        }

        Optional<Transaksi> data = repo.findById(id);
        if (data.isPresent()) {
            repo.deleteById(id);
            return true;
        }

        return false;
    }
}
