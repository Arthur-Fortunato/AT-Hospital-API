package com.example.athospital.configuracao;

import com.example.athospital.entity.Medico;
import com.example.athospital.entity.Paciente;
import com.example.athospital.repository.MedicoRepository;
import com.example.athospital.repository.PacienteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataLoader implements CommandLineRunner {
    private final MedicoRepository medicoRepository;
    private final PacienteRepository pacienteRepository;

    public DataLoader(MedicoRepository medicoRepository, PacienteRepository pacienteRepository) {
        this.medicoRepository = medicoRepository;
        this.pacienteRepository = pacienteRepository;
    }

    @Override
    public void run(String... args) {
        if (medicoRepository.count() == 0) {
            medicoRepository.save(new Medico(null, "Arthur Ribeiro", "12345", "Neurologista", null));
            medicoRepository.save(new Medico(null, "Cristiano Ronaldo", "54321", "Cardiologista", null));
        }

        if (pacienteRepository.count() == 0) {
            pacienteRepository.save(new Paciente(null, "Luiza", "12345678901", LocalDate.of(2000, 1, 10), "21912345678", null, null));
            pacienteRepository.save(new Paciente(null, "Marcos", "98765432101", LocalDate.of(1990, 12, 20), "21987654321", null, null));
        }
    }
}