package com.trabalho.senai.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class EventoDto {
    private String titulo;
    private String descricao;
    private LocalDateTime dataHora;
    private Integer capacidad;
    private BigDecimal preco;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public Integer getCapacidade() {
        return capacidad;
    }

    public void setCapacidade(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }
}