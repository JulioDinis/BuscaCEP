package br.com.desafio_nava.BuscaCEP.service;

import br.com.desafio_nava.BuscaCEP.dto.EstatisticasConsultasResponse;
import br.com.desafio_nava.BuscaCEP.entity.LogConsulta;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;

public interface LogService {
    Page<LogConsulta> listar(Pageable pageable);

    List<LogConsulta> buscarPorCep(String cep);

    List<LogConsulta> buscarUltimas();

    List<LogConsulta> buscarPorPeriodo(LocalDateTime inicio, LocalDateTime fim);

    EstatisticasConsultasResponse obterEstatisticas();
}
