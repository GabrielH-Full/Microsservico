package com.gabriel.lojavirtualbff.service;


import com.gabriel.lojavirtualbff.api.request.CartaoRequestDTO;
import com.gabriel.lojavirtualbff.infra.clients.pagamentoclient.PagamentoClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public class PagamentoService {

    private final PagamentoClient pagamentoClient;

    public PagamentoService(PagamentoClient pagamentoClient) {
        this.pagamentoClient = pagamentoClient;
    }

    public Boolean verificaPagamento(CartaoRequestDTO cartaoRequestDTO) {
        return pagamentoClient.verificaPagamento(cartaoRequestDTO);
    }
}
