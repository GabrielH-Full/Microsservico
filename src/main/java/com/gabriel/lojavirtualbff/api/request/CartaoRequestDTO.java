package com.gabriel.lojavirtualbff.api.request;

import lombok.Builder;

import java.math.BigDecimal;


@Builder
public class CartaoRequestDTO {
    private String nome;
    private String numeroDoCartao;
    private String cvv;
    private String mes;
    private String ano;
    private BigDecimal valor;
    private EnderecoRequestDTO enderecoRequestDTO;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNumeroDoCartao() {
        return numeroDoCartao;
    }

    public void setNumeroDoCartao(String numeroDoCartao) {
        this.numeroDoCartao = numeroDoCartao;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String ccv) {
        this.cvv = cvv;
    }

    public String getMes() {
        return mes;
    }

    public void setMes(String mes) {
        this.mes = mes;
    }

    public String getAno() {
        return ano;
    }

    public void setAno(String ano) {
        this.ano = ano;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public EnderecoRequestDTO getEnderecoRequestDTO() {
        return enderecoRequestDTO;
    }

    public void setEnderecoRequestDTO(EnderecoRequestDTO enderecoRequestDTO) {
        this.enderecoRequestDTO = enderecoRequestDTO;
    }
}
