package com.example.athospital.service;

import com.example.athospital.dto.request.PacienteRequestDTO;
import com.example.athospital.dto.response.PacienteResponseDTO;
import com.example.athospital.entity.Paciente;
import com.example.athospital.repository.PacienteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PacienteServiceTest {
    @Mock
    private PacienteRepository pacienteRepository;
    @InjectMocks
    private PacienteService pacienteService;

    @Test
    void deveCadastrarPaciente() {
        PacienteRequestDTO dto = new PacienteRequestDTO("Lionel Messi", "12345678901", LocalDate.of(2000, 1, 10), "21123456789");
        Paciente pacienteSalvo = new Paciente(1L, "Lionel Messi", "12345678901", LocalDate.of(2000, 1, 10), "21123456789", null, null);
        when(pacienteRepository.save(any(Paciente.class))).thenReturn(pacienteSalvo);
        PacienteResponseDTO resultado = pacienteService.cadastrarPaciente(dto);
        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Lionel Messi", resultado.getNome());
        verify(pacienteRepository, times(1)).save(any(Paciente.class));
    }

    @Test
    void deveBuscarPacientePorId() {
        Paciente paciente = new Paciente(1L, "Luiza Martins", "10987654321", LocalDate.of(1995, 5, 12), "219876543210", null, null);
        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(paciente));
        PacienteResponseDTO resultado = pacienteService.buscarPacientePorId(1L);
        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Luiza Martins", resultado.getNome());
        verify(pacienteRepository, times(1)).findById(1L);
    }

    @Test
    void deveRemoverPacientePorId() {
        Paciente paciente = new Paciente(1L, "Luiza Martins", "10987654321", LocalDate.of(1995, 5, 12), "219876543210", null, null);
        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(paciente));
        pacienteService.removerPacientePorId(1L);
        verify(pacienteRepository, times(1)).findById(1L);
        verify(pacienteRepository, times(1)).delete(paciente);
    }

    @Test
    void deveLancarErroParaPacienteInexistente() {
        when(pacienteRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> {pacienteService.buscarPacientePorId(99L);});
        verify(pacienteRepository, times(1)).findById(99L);
    }
}