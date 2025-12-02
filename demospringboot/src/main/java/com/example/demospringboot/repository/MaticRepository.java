package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Matic;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaticRepository extends JpaRepository<Matic, String> {
}
