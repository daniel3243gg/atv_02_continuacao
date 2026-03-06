package com.example.sistema_de_cadastro.service;

import com.example.sistema_de_cadastro.model.Curso;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CursoService {

    private final Map<Long, Curso> cursos;

    public CursoService() {
        this.cursos = Map.of(
            1L, new Curso(1L, "Engenharia de Software"),
            2L, new Curso(2L, "Ciência da Computação"),
            3L, new Curso(3L, "Sistemas de Informação"),
            4L, new Curso(4L, "Análise e Desenvolvimento de Sistemas"),
            5L, new Curso(5L, "Engenharia da Computação")
        );
    }

    public List<String> listarCursos() {
        return cursos.values().stream()
                .map(Curso::getNome)
                .collect(Collectors.toList());
    }

    public Optional<Curso> buscarCursoPorId(Long id) {
        return Optional.ofNullable(cursos.get(id));
    }

    public List<Curso> listarTodosCursos() {
        return new ArrayList<>(cursos.values());
    }
}
