package com.example.sistema_de_cadastro.dto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SistemaInfoDTO {
    private String nome;
    private String versao;
    private String dataHora;
    private String status;

    public SistemaInfoDTO() {
        this.nome = "Sistema de Cadastro de Estudantes";
        this.versao = "1.0.0";
        this.dataHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        this.status = "operacional";
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getVersao() {
        return versao;
    }

    public void setVersao(String versao) {
        this.versao = versao;
    }

    public String getDataHora() {
        return dataHora;
    }

    public void setDataHora(String dataHora) {
        this.dataHora = dataHora;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
