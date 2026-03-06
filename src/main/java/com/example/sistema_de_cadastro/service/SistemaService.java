package com.example.sistema_de_cadastro.service;

import com.example.sistema_de_cadastro.dto.SistemaInfoDTO;
import org.springframework.stereotype.Service;

@Service
public class SistemaService {

    public SistemaInfoDTO obterInformacoesSistema() {
        return new SistemaInfoDTO();
    }
}
