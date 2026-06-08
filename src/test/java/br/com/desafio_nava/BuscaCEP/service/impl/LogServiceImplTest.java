package br.com.desafio_nava.BuscaCEP.service.impl;

import br.com.desafio_nava.BuscaCEP.dto.EstatisticasConsultasResponse;
import br.com.desafio_nava.BuscaCEP.entity.LogConsulta;
import br.com.desafio_nava.BuscaCEP.repository.LogConsultaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LogServiceImplTest {

    @Mock
    LogConsultaRepository logConsultaRepository;

    @InjectMocks
    LogServiceImpl service;

    private LogConsulta criarLog(String cep) {
        return LogConsulta.builder()
                .id(1L)
                .cep(cep)
                .dataHoraConsulta(LocalDateTime.now())
                .respostaConsultaJson("{\"cep\":\"" + cep + "\"}")
                .build();
    }


    @Test
    void testListar_DeveRetornarPaginaDeLogs() {

        Pageable pageable = PageRequest.of(0, 10);
        List<LogConsulta> logs = List.of(criarLog("19470013"), criarLog("01310100"));
        Page<LogConsulta> paginaEsperada = new PageImpl<>(logs, pageable, logs.size());

        when(logConsultaRepository.findAll(pageable)).thenReturn(paginaEsperada);

        Page<LogConsulta> resultado = service.listar(pageable);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getTotalElements()).isEqualTo(2);
        assertThat(resultado.getContent()).extracting(LogConsulta::getCep)
                .containsExactly("19470013", "01310100");

        verify(logConsultaRepository, times(1)).findAll(pageable);
    }

    @Test
    void testBuscarPorCep_DeveRetornarLogsDosCep() {

        String cep = "19470013";
        List<LogConsulta> logsEsperados = List.of(criarLog(cep), criarLog(cep));

        when(logConsultaRepository.findLogByCep(cep)).thenReturn(logsEsperados);

        List<LogConsulta> resultado = service.buscarPorCep(cep);

        assertThat(resultado).hasSize(2);
        assertThat(resultado).allMatch(log -> log.getCep().equals(cep));

        verify(logConsultaRepository, times(1)).findLogByCep(cep);
    }

    @Test
    void testBuscarPorCep_QuandoNaoExisteLogs_DeveRetornarListaVazia() {

        when(logConsultaRepository.findLogByCep("00000000")).thenReturn(List.of());

        List<LogConsulta> resultado = service.buscarPorCep("00000000");

        assertThat(resultado).isEmpty();
    }

    @Test
    void testBuscarUltimas_DeveRetornarTop10Logs() {

        List<LogConsulta> top10 = List.of(
                criarLog("01310100"), criarLog("19470013"), criarLog("20040020")
        );

        when(logConsultaRepository.findTop10ByOrderByDataHoraConsultaDesc()).thenReturn(top10);

        List<LogConsulta> resultado = service.buscarUltimas();

        assertThat(resultado).hasSize(3);
        verify(logConsultaRepository, times(1)).findTop10ByOrderByDataHoraConsultaDesc();
    }


    @Test
    void testBuscarPorPeriodo_DeveRetornarLogsNoPeriodo() {

        LocalDateTime inicio = LocalDateTime.now().minusDays(7);
        LocalDateTime fim = LocalDateTime.now();
        List<LogConsulta> logsEsperados = List.of(criarLog("19470013"));

        when(logConsultaRepository.findByDataHoraConsultaBetween(inicio, fim))
                .thenReturn(logsEsperados);

        List<LogConsulta> resultado = service.buscarPorPeriodo(inicio, fim);

        assertThat(resultado).hasSize(1);
        verify(logConsultaRepository, times(1))
                .findByDataHoraConsultaBetween(inicio, fim);
    }

    @Test
    void testObterEstatisticas_DeveRetornarEstatisticasCorretas() {

        when(logConsultaRepository.count()).thenReturn(100L);
        when(logConsultaRepository.contarCEPsDiferentes()).thenReturn(30L);
        when(logConsultaRepository.buscarCepMaisConsultado()).thenReturn("19470013");
        when(logConsultaRepository.countByDataHoraConsultaAfter(any(LocalDateTime.class)))
                .thenReturn(10L)   // consultasHoje
                .thenReturn(50L);  // consultasUltimos7Dias

        EstatisticasConsultasResponse resultado = service.obterEstatisticas();

        assertThat(resultado).isNotNull();
        assertThat(resultado.totalConsultas()).isEqualTo(100L);
        assertThat(resultado.cepsDistintos()).isEqualTo(30L);
        assertThat(resultado.cepMaisConsultado()).isEqualTo("19470013");
        assertThat(resultado.consultasHoje()).isEqualTo(10L);
        assertThat(resultado.consultasUltimos7Dias()).isEqualTo(50L);

        verify(logConsultaRepository, times(1)).count();
        verify(logConsultaRepository, times(1)).contarCEPsDiferentes();
        verify(logConsultaRepository, times(1)).buscarCepMaisConsultado();
        verify(logConsultaRepository, times(2)).countByDataHoraConsultaAfter(any());
    }
}
