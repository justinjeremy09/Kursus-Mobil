package com.example.demospringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demospringboot.entity.Instruktur;

@Repository
public interface InstrukturRepository extends JpaRepository<Instruktur, String> {
    Instruktur findByUsername(String username);
}
