package com.example.athospital.controller;

import com.example.athospital.entity.Medico;
import com.example.athospital.service.MedicoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicos")
public class MedicoController {

    private final MedicoService medicoService;

    public MedicoController(MedicoService medicoService) {
        this.medicoService = medicoService;
    }

    @PostMapping
    public Medico cadastrar(@RequestBody Medico medico) {
        return medicoService.cadastrarMedico(medico);
    }

    @GetMapping
    public List<Medico> listar() {
        return medicoService.listarMedicos();
    }
}