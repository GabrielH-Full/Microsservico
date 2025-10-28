package com.gabriel.lojavirtualbff.service;

import com.gabriel.lojavirtualbff.api.response.ProductResponseDTO;
import com.gabriel.lojavirtualbff.infra.clients.produtosclients.ProdutosClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutosService {

    private final ProdutosClient produtosClient;

    public ProdutosService(ProdutosClient produtosClient) {
        this.produtosClient = produtosClient;
    }

    public List<ProductResponseDTO> buscasTodosPrdutos(){
        return produtosClient.buscaProdutos();
    }

    public ProductResponseDTO buscaProdutoPorNome(String nome){
        return produtosClient.buscaProdutoPorNome(nome);
    }
}
