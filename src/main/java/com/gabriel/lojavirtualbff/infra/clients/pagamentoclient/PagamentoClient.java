package com.gabriel.lojavirtualbff.infra.clients.pagamentoclient;

import com.gabriel.lojavirtualbff.api.request.CartaoRequestDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(value = "pagamento-api", url = "http://localhost:8383")
public interface PagamentoClient {
    @PostMapping("/pagamento")
    Boolean verificaPagamento(@RequestBody CartaoRequestDTO cartaoRequestDTO);
}
