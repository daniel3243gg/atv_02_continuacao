package com.example.sistema_de_cadastro.controller;

import com.example.sistema_de_cadastro.dto.EstudanteInfoDTO;
import com.example.sistema_de_cadastro.service.EstudanteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/estudantes")
public class EstudanteController {

    private final EstudanteService estudanteService;

    public EstudanteController(EstudanteService estudanteService) {
        this.estudanteService = estudanteService;
    }

    @GetMapping("/{matricula}")
    public ResponseEntity<EstudanteInfoDTO> buscarEstudantePorMatricula(@PathVariable String matricula) {
        return estudanteService.buscarEstudantePorMatricula(matricula)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/por-curso")
    public ResponseEntity<List<EstudanteInfoDTO>> buscarEstudantesPorCurso(@RequestParam String curso) {
        List<EstudanteInfoDTO> estudantes = estudanteService.buscarEstudantesPorCurso(curso);
        return ResponseEntity.ok(estudantes);
    }
}
