package com.example.athospital.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Paciente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String cpf;
    private LocalDate dataNascimento;
    private String telefone;
    @OneToMany(mappedBy = "paciente")
    @JsonIgnore
    private List<Consulta> consultas;
    @OneToMany(mappedBy = "paciente")
    @JsonIgnore
    private List<Internacao> internacoes;
}
