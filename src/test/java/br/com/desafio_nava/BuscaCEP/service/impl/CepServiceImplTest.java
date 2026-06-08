package br.com.desafio_nava.BuscaCEP.service.impl;

import br.com.desafio_nava.BuscaCEP.client.CepClient;
import br.com.desafio_nava.BuscaCEP.dto.CepResponse;
import br.com.desafio_nava.BuscaCEP.exception.CepNaoEncontradoException;
import br.com.desafio_nava.BuscaCEP.exception.ServicoCepIndisponivelException;
import br.com.desafio_nava.BuscaCEP.repository.LogConsultaRepository;
import feign.FeignException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CepServiceImplTest {

    @Mock
    private LogConsultaRepository logConsultaRepository;

    @Mock
    private CepClient cepClient;

    @InjectMocks
    private CepServiceImpl service;


    @Test
    void testBuscarCep_QuandoCepValido_DeveRetornarCepResponse() {

        String cep = "19470013";
        CepResponse respostaEsperada = new CepResponse(
                "19470-013",
                "Rua Florianopolis",
                "Centro",
                "Presidente Epitácio",
                "SP"
        );

        when(cepClient.buscarCep(cep)).thenReturn(respostaEsperada);

        CepResponse resultado = service.buscar(cep);

        assertThat(resultado).isNotNull();
        assertThat(resultado.cep()).isEqualTo("19470-013");
        assertThat(resultado.logradouro()).isEqualTo("Rua Florianopolis");
        assertThat(resultado.bairro()).isEqualTo("Centro");
        assertThat(resultado.cidade()).isEqualTo("Presidente Epitácio");
        assertThat(resultado.uf()).isEqualTo("SP");

        verify(cepClient, times(1)).buscarCep(cep);
        verify(logConsultaRepository, times(1)).save(any());
    }


    @Test
    void testBuscarCep_QuandoCepNaoEncontrado_DeveLancarCepNaoEncontradoException() {

        String cep = "19470014";
        when(cepClient.buscarCep(cep)).thenThrow(FeignException.NotFound.class);

        assertThatThrownBy(() -> service.buscar(cep))
                .isInstanceOf(CepNaoEncontradoException.class)
                .hasMessageContaining(cep);

    }

    @Test
    void testBuscarCep_QuandoServicoCepIndisponivel_DeveLancarServicoCepIndisponivelException() {

        String cep = "19470013";
        when(cepClient.buscarCep(cep)).thenThrow(FeignException.ServiceUnavailable.class);

        assertThatThrownBy(() -> service.buscar(cep))
                .isInstanceOf(ServicoCepIndisponivelException.class)
                .hasMessage("Serviço de consulta de CEP indisponível");
    }
}