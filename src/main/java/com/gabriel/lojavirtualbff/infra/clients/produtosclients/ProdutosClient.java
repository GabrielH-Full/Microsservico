package com.gabriel.lojavirtualbff.infra.clients.produtosclients;


import com.gabriel.lojavirtualbff.api.response.ProductResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(value = "fake-api", url = "http://localhost:8181")
public interface ProdutosClient {

    @GetMapping("/products/")
    List<ProductResponseDTO> buscaProdutos();

    @GetMapping("/products/nome/{nome}")
    ProductResponseDTO buscaProdutoPorNome(@PathVariable("nome") String nome);

}
