package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Manual;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ManualRepository extends JpaRepository<Manual, String> {
}
