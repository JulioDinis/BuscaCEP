package br.com.desafio_nava.BuscaCEP.dto;

public record ErroResponse(
        String codigo,
        String mensagem
) {
}