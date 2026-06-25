package com.example.athospital.service;

import com.example.athospital.entity.Consulta;
import com.example.athospital.entity.Medico;
import com.example.athospital.entity.Paciente;
import com.example.athospital.repository.ConsultaRepository;
import com.example.athospital.repository.MedicoRepository;
import com.example.athospital.repository.PacienteRepository;
import org.springframework.stereotype.Service;

@Service
public class ConsultaService {
    private final ConsultaRepository consultaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;

    public ConsultaService(ConsultaRepository consultaRepository, PacienteRepository pacienteRepository, MedicoRepository medicoRepository) {
        this.consultaRepository = consultaRepository;
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
    }

    public Consulta cadastrarConsulta(Consulta consulta) {
        Long pacienteId = consulta.getPaciente().getId();
        Long medicoId = consulta.getMedico().getId();
        Paciente paciente = pacienteRepository.findById(pacienteId).orElseThrow(() -> new RuntimeException("Nenhum Paciente encontrado"));
        Medico medico = medicoRepository.findById(medicoId).orElseThrow(() -> new RuntimeException("Nenhum Medico encontrado"));
        consulta.setPaciente(paciente);
        consulta.setMedico(medico);
        return consultaRepository.save(consulta);
    }
}