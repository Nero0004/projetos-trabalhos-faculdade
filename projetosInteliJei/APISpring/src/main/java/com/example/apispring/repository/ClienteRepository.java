package com.example.apispring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.apispring.model.Cliente;
@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
