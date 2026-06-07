package br.com.desafio_nava.BuscaCEP.service.impl;

import br.com.desafio_nava.BuscaCEP.dto.EstatisticasConsultasResponse;
import br.com.desafio_nava.BuscaCEP.entity.LogConsulta;
import br.com.desafio_nava.BuscaCEP.repository.LogConsultaRepository;
import br.com.desafio_nava.BuscaCEP.service.LogService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class LogServiceImpl implements LogService {

    private final LogConsultaRepository repository;

    @Override
    public Page<LogConsulta> listar(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Override
    public List<LogConsulta> buscarPorCep(String cep) {
        return repository.findLogByCep(cep);
    }

    @Override
    public List<LogConsulta> buscarUltimas() {
        return repository.findTop10ByOrderByDataHoraConsultaDesc();
    }

    @Override
    public List<LogConsulta> buscarPorPeriodo(LocalDateTime inicio, LocalDateTime fim) {
        return repository.findByDataHoraConsultaBetween(inicio, fim);
    }

    @Override
    public EstatisticasConsultasResponse obterEstatisticas() {
        Long totalConsultas = repository.count();

        Long cepsDiferentes = repository.contarCEPsDiferentes();

        String cepMaisConsultado = repository.buscarCepMaisConsultado();

        Long consultasHoje = repository.countByDataHoraConsultaAfter(
                LocalDate.now().atStartOfDay()
        );

        Long consultasUltimos7Dias = repository.countByDataHoraConsultaAfter(
                LocalDateTime.now().minusDays(7)
        );

        return new EstatisticasConsultasResponse(
                totalConsultas,
                cepsDiferentes,
                cepMaisConsultado,
                consultasHoje,
                consultasUltimos7Dias
        );

    }
}
