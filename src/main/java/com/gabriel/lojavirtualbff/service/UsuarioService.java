package com.gabriel.lojavirtualbff.service;

import com.gabriel.lojavirtualbff.api.request.UsuarioRequestDTO;
import com.gabriel.lojavirtualbff.api.response.UsuarioResponseDTO;
import com.gabriel.lojavirtualbff.infra.clients.usuarioclient.UsuarioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioClient usuarioClient;

    public UsuarioService(UsuarioClient usuarioClient) {
        this.usuarioClient = usuarioClient;
    }

    public UsuarioResponseDTO cadastroUsuario(UsuarioRequestDTO usuarioRequestDTO) {
        return usuarioClient.gravarDadosUsuario(usuarioRequestDTO);
    }

    public UsuarioResponseDTO buscarCadastroEmail(String email) {
        return usuarioClient.buscarUsuarioPorEmail(email);
    }

    public void deletarUsuario(String email) {
        usuarioClient.deletarUsuario(email);
    }
}
