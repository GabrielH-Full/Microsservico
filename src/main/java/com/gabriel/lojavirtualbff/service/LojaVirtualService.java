package com.gabriel.lojavirtualbff.service;

import com.gabriel.lojavirtualbff.api.converter.LojaVirtualConverter;
import com.gabriel.lojavirtualbff.api.request.CompraRequestDTO;
import com.gabriel.lojavirtualbff.api.response.ProductResponseDTO;
import com.gabriel.lojavirtualbff.api.response.UsuarioResponseDTO;
import org.springframework.stereotype.Service;

@Service
public class LojaVirtualService {

    private final ProdutosService produtosService;
    private final  PagamentoService pagamentoService;
    private final UsuarioService usuarioService;
    private final LojaVirtualConverter lojaVirtualConverter;

    public LojaVirtualService(ProdutosService produtosService, PagamentoService pagamentoService, UsuarioService usuarioService, LojaVirtualConverter lojaVirtualConverter) {
        this.produtosService = produtosService;
        this.pagamentoService = pagamentoService;
        this.usuarioService = usuarioService;
        this.lojaVirtualConverter = lojaVirtualConverter;
    }

    public String realizaCompraProduto(CompraRequestDTO compraRequestDTO) {

        UsuarioResponseDTO usuario =  buscaDadosUsuario(compraRequestDTO.getEmail());
        ProductResponseDTO productResponseDTO = buscaDadosProduto(compraRequestDTO.getProduto());
        Boolean response = pagamentoService.verificaPagamento(lojaVirtualConverter.toCartaoRequestDTO(usuario.getNome(),
                compraRequestDTO, productResponseDTO.getPrice(), usuario.getEndereco()));

        return response ? "Pagamento aprovado" : "Pagameto Negado";
    }

    private UsuarioResponseDTO buscaDadosUsuario(String email){
       return usuarioService.buscarCadastroEmail(email);
    }

    private ProductResponseDTO buscaDadosProduto(String nome){
        return produtosService.buscaProdutoPorNome(nome);
    }
}
