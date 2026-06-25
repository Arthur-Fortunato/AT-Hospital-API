package com.example.athospital.service;

import com.example.athospital.entity.Medico;
import com.example.athospital.repository.MedicoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MedicoServiceTest {
    @Mock
    private MedicoRepository medicoRepository;
    @InjectMocks
    private MedicoService medicoService;

    @Test
    void deveCadastrarMedico() {
        Medico medico = new Medico(null, "Martinho da Vila", "98456", "Cardiologista", null);
        Medico medicoSalvo = new Medico(1L, "Martinho da Vila", "98456", "Cardiologista", null);
        when(medicoRepository.save(medico)).thenReturn(medicoSalvo);
        Medico resultado = medicoService.cadastrarMedico(medico);
        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Martinho da Vila", resultado.getNome());
        assertEquals("Cardiologista", resultado.getEspecialidade());
        verify(medicoRepository, times(1)).save(medico);
    }
}