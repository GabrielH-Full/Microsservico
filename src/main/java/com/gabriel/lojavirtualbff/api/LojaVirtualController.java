package com.gabriel.lojavirtualbff.api;


import com.gabriel.lojavirtualbff.api.request.CompraRequestDTO;
import com.gabriel.lojavirtualbff.api.request.UsuarioRequestDTO;
import com.gabriel.lojavirtualbff.api.response.ProductResponseDTO;
import com.gabriel.lojavirtualbff.api.response.UsuarioResponseDTO;
import com.gabriel.lojavirtualbff.infra.clients.produtosclients.ProdutosClient;
import com.gabriel.lojavirtualbff.infra.clients.usuarioclient.UsuarioClient;
import com.gabriel.lojavirtualbff.service.LojaVirtualService;
import com.gabriel.lojavirtualbff.service.ProdutosService;
import com.gabriel.lojavirtualbff.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/loja-virtual")
@RequiredArgsConstructor
@Tag(name = "loja-virtual-api")

public class LojaVirtualController {
    private final ProdutosClient produtosClient;
    private final UsuarioClient usuarioClient;
    private final UsuarioService usuarioService;
    private final LojaVirtualService lojaVirtualService;
    private final ProdutosService produtosService;

    @Autowired
    public LojaVirtualController(UsuarioClient usuarioClient, ProdutosClient produtosClient, UsuarioService usuarioService, LojaVirtualService lojaVirtualService, ProdutosService produtosService) {
        this.usuarioClient = usuarioClient;
        this.produtosClient = produtosClient;
        this.usuarioService = usuarioService;
        this.lojaVirtualService = lojaVirtualService;
        this.produtosService = produtosService;
    }

    @Operation(summary = "Busca todos os produtos da API", method = "GET")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Busca realizada com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro ao realizar a busca dos dados")
    })
    @GetMapping("/products")
    public ResponseEntity<List<ProductResponseDTO>> buscaProdutos() {
        return ResponseEntity.ok(produtosClient.buscaProdutos());
    }

    @Operation(summary = "Busca produto por nome", method = "GET")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Busca realizada com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro ao realizar a busca dos dados")
    })
    @GetMapping("/products/{nome}")
    public ResponseEntity<ProductResponseDTO> buscaProdutosPorNome(@PathVariable ("nome") String nome) {
        return ResponseEntity.ok(produtosService.buscaProdutoPorNome(nome));
    }

    @Operation(summary = "Cadastro de dados do Usuario", method = "POST")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cadastro realizada com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro ao realizar o Cadastro")
    })
    @PostMapping("/usuario")
    public ResponseEntity<UsuarioResponseDTO> gravarDadosUsuario(@RequestBody UsuarioRequestDTO usuarioRequestDTO) {
        return ResponseEntity.ok(usuarioClient.gravarDadosUsuario(usuarioRequestDTO));
    }

    @Operation(summary = "Buscar Usuario por email", method = "GET")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Busca realizada com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro ao realizar a busca do usuario por email")
    })
    @GetMapping("/usuario/{email}")
    public ResponseEntity<UsuarioResponseDTO> buscarUsuarioPorEmail(@RequestParam ("email") String email) {
        return ResponseEntity.ok(usuarioClient.buscarUsuarioPorEmail(email));
    }

    @Operation(summary = "Deletar Usuario", method = "DELETE")
    @DeleteMapping("/usuario/{email}")
    public ResponseEntity<Void> deletarUsuario(@RequestParam ("email") String email) {
        usuarioClient.deletarUsuario(email);
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Realizar compra do produto", method = "POST")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Compra realizada com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro ao realizar a compra")
    })
    @PostMapping("/pagamento/compra")
    public ResponseEntity<String> compraProdutors(@RequestBody CompraRequestDTO compraRequestDTO) {
        return ResponseEntity.ok(lojaVirtualService.realizaCompraProduto(compraRequestDTO));
    }

}
