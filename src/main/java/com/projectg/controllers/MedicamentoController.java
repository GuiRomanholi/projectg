package com.projectg.controllers;

import com.projectg.dto.MedicamentoRequestDTO;
import com.projectg.dto.MedicamentoResponseDTO;
import com.projectg.service.MedicamentoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/medicamentos")
public class MedicamentoController {

    private final MedicamentoService medicamentoService;

    // Injeção via construtor (sem Lombok)
    public MedicamentoController(MedicamentoService medicamentoService) {
        this.medicamentoService = medicamentoService;
    }

    @PostMapping
    public MedicamentoResponseDTO criar(@RequestBody MedicamentoRequestDTO dto) {
        return medicamentoService.criar(dto);
    }
}
