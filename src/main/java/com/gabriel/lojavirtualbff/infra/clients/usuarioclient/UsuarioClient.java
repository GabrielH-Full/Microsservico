package com.gabriel.lojavirtualbff.infra.clients.usuarioclient;

import com.gabriel.lojavirtualbff.api.request.UsuarioRequestDTO;
import com.gabriel.lojavirtualbff.api.response.UsuarioResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(value = "usuario-api", url = "localhost:8282")
public interface UsuarioClient {

    @PostMapping("/user")
    UsuarioResponseDTO gravarDadosUsuario(@RequestBody UsuarioRequestDTO usuarioRequestDTO);

    @GetMapping("/user")
    UsuarioResponseDTO buscarUsuarioPorEmail(@RequestParam("email") String email);

    @DeleteMapping("/user")
    Void deletarUsuario(@RequestParam ("email") String email);
}
