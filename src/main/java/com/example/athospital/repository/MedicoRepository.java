package com.example.athospital.repository;

import com.example.athospital.entity.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MedicoRepository extends JpaRepository<Medico, Long> {
    @Query("SELECT m FROM Medico AS m LEFT JOIN m.consultas AS c GROUP BY m ORDER BY COUNT(c) DESC")
    List<Medico> findMedicosByQuantidadeConsultas();
}