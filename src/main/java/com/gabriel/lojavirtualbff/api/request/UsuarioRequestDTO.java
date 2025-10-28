package com.gabriel.lojavirtualbff.api.request;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor

public class UsuarioRequestDTO {
    private String nome;
    private String email;
    private String documento;
    private EnderecoRequestDTO endereco1;

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getDocumento() {
        return documento;
    }

    public EnderecoRequestDTO getEndereco() {
        return endereco1;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public void setEndereco(EnderecoRequestDTO endereco) {
        this.endereco1 = endereco;
    }
}
    