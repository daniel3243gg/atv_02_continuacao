package com.example.sistema_de_cadastro.service;

import com.example.sistema_de_cadastro.dto.EstudanteInfoDTO;
import com.example.sistema_de_cadastro.model.Estudante;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EstudanteService {

    private final Map<String, Estudante> estudantes;

    public EstudanteService() {
        this.estudantes = Map.of(
            "2024001", new Estudante("2024001", "João Silva", "Engenharia de Software", 3, "ativo"),
            "2024002", new Estudante("2024002", "Maria Santos", "Ciência da Computação", 5, "ativo"),
            "2024003", new Estudante("2024003", "Pedro Oliveira", "Sistemas de Informação", 2, "trancado")
        );
    }

    public Optional<EstudanteInfoDTO> buscarEstudantePorMatricula(String matricula) {
        return Optional.ofNullable(estudantes.get(matricula))
                .map(estudante -> new EstudanteInfoDTO(
                    estudante.getMatricula(),
                    estudante.getNome(),
                    estudante.getCurso(),
                    estudante.getSemestre(),
                    estudante.getSituacao()
                ));
    }

    public List<EstudanteInfoDTO> buscarEstudantesPorCurso(String curso) {
        return estudantes.values().stream()
                .filter(estudante -> estudante.getCurso().equalsIgnoreCase(curso))
                .map(estudante -> new EstudanteInfoDTO(
                    estudante.getMatricula(),
                    estudante.getNome(),
                    estudante.getCurso(),
                    estudante.getSemestre(),
                    estudante.getSituacao()
                ))
                .collect(Collectors.toList());
    }
}
