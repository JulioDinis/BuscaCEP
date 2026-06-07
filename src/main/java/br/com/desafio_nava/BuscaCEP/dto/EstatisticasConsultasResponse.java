package br.com.desafio_nava.BuscaCEP.dto;

public record EstatisticasConsultasResponse(
        Long totalConsultas,
        Long cepsDistintos,
        String cepMaisConsultado,
        Long consultasHoje,
        Long consultasUltimos7Dias

) {
}
