package com.example.demospringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demospringboot.entity.Murid;

public interface MuridRepository extends JpaRepository<Murid, String> {

}
