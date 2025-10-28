package com.gabriel.lojavirtualbff.api.converter;

import com.gabriel.lojavirtualbff.api.request.CartaoRequestDTO;
import com.gabriel.lojavirtualbff.api.request.CompraRequestDTO;
import com.gabriel.lojavirtualbff.api.request.EnderecoRequestDTO;
import com.gabriel.lojavirtualbff.api.response.EnderecoResponseDTO;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
    public class LojaVirtualConverter {

        public CartaoRequestDTO toCartaoRequestDTO (String nome, CompraRequestDTO compraRequestDTO, BigDecimal valor,
                                                    EnderecoResponseDTO enderecoResponseDTO) {
            CartaoRequestDTO cartaoRequestDTO = new CartaoRequestDTO();

            cartaoRequestDTO.setNome(nome);
            cartaoRequestDTO.setEnderecoRequestDTO(toEnderecoRequestDTO(enderecoResponseDTO));
            cartaoRequestDTO.setValor(valor);
            cartaoRequestDTO.setCvv(compraRequestDTO.getCvv());
            cartaoRequestDTO.setNumeroDoCartao(compraRequestDTO.getNumeroCartao());
            cartaoRequestDTO.setMes(compraRequestDTO.getMes());
            cartaoRequestDTO.setAno(compraRequestDTO.getAno());
            return cartaoRequestDTO;
        }


        public EnderecoRequestDTO toEnderecoRequestDTO(EnderecoResponseDTO enderecoResponseDTO) {
            EnderecoRequestDTO enderecoRequestDTO = new EnderecoRequestDTO();

            enderecoRequestDTO.setRua(enderecoResponseDTO.getRua());
            enderecoRequestDTO.setNumero(enderecoResponseDTO.getNumero());
            enderecoRequestDTO.setBairro(enderecoResponseDTO.getBairro());
            enderecoRequestDTO.setComplemento(enderecoResponseDTO.getComplemento());
            enderecoRequestDTO.setCidade(enderecoResponseDTO.getCidade());
            enderecoRequestDTO.setCep(enderecoResponseDTO.getCep());

            return enderecoRequestDTO;
        }
    }
