package com.example.athospital.controller;

import com.example.athospital.entity.Consulta;
import com.example.athospital.service.ConsultaService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/consultas")
public class ConsultaController {
    private final ConsultaService consultaService;

    public ConsultaController(ConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    @PostMapping
    public Consulta cadastrar(@RequestBody Consulta consulta) {
        return consultaService.cadastrarConsulta(consulta);
    }
}