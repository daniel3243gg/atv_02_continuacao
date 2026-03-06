package com.example.sistema_de_cadastro.controller;

import com.example.sistema_de_cadastro.dto.SistemaInfoDTO;
import com.example.sistema_de_cadastro.service.SistemaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sistema")
public class SistemaController {

    private final SistemaService sistemaService;

    public SistemaController(SistemaService sistemaService) {
        this.sistemaService = sistemaService;
    }

    @GetMapping("/info")
    public ResponseEntity<SistemaInfoDTO> obterInformacoesSistema() {
        return ResponseEntity.ok(sistemaService.obterInformacoesSistema());
    }
}
