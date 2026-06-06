package br.com.desafio_nava.BuscaCEP.dto;

public record CepResponse(
        String cep,
        String logradouro,
        String bairro,
        String cidade,
        String uf
) { }