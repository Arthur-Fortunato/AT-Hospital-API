package com.example.athospital.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PacienteRequestDTO {
    private String nome;
    private String cpf;
    private LocalDate dataNascimento;
    private String telefone;
}