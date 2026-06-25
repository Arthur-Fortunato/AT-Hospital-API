package com.example.athospital.service;

import com.example.athospital.dto.request.PacienteRequestDTO;
import com.example.athospital.dto.response.PacienteResponseDTO;
import com.example.athospital.entity.Paciente;
import com.example.athospital.repository.PacienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {
    private final PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    public PacienteResponseDTO cadastrarPaciente(PacienteRequestDTO dto) {
        Paciente paciente = new Paciente();
        paciente.setNome(dto.getNome());
        paciente.setCpf(dto.getCpf());
        paciente.setDataNascimento(dto.getDataNascimento());
        paciente.setTelefone(dto.getTelefone());
        Paciente salvo = pacienteRepository.save(paciente);
        return new PacienteResponseDTO(salvo.getId(), salvo.getNome(), salvo.getCpf(), salvo.getDataNascimento(), salvo.getTelefone());
    }

    public PacienteResponseDTO buscarPacientePorId(Long id) {
        Paciente paciente = pacienteRepository.findById(id).orElseThrow(() -> new RuntimeException("Paciente Não encontrado"));
        return new PacienteResponseDTO(paciente.getId(), paciente.getNome(), paciente.getCpf(), paciente.getDataNascimento(), paciente.getTelefone());
    }

    public List<PacienteResponseDTO> listarPacientes() {
        return pacienteRepository.findAll().stream()
                .map(paciente -> new PacienteResponseDTO(paciente.getId(), paciente.getNome(), paciente.getCpf(), paciente.getDataNascimento(), paciente.getTelefone()))
                .toList();
    }

    public void removerPacientePorId(Long id) {
        Paciente paciente = pacienteRepository.findById(id).orElseThrow(() -> new RuntimeException("Paciente Não encontrado"));
        pacienteRepository.delete(paciente);
    }
}