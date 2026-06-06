package br.com.desafio_nava.BuscaCEP.service.impl;

import br.com.desafio_nava.BuscaCEP.client.CepClient;
import br.com.desafio_nava.BuscaCEP.dto.CepResponse;
import br.com.desafio_nava.BuscaCEP.entity.LogConsulta;
import br.com.desafio_nava.BuscaCEP.exception.CepNaoEncontradoException;
import br.com.desafio_nava.BuscaCEP.exception.ServicoCepIndisponivelException;
import br.com.desafio_nava.BuscaCEP.repository.LogConsultaRepository;
import br.com.desafio_nava.BuscaCEP.service.CepService;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.logging.Logger;

@Service
@RequiredArgsConstructor
@Slf4j
public class CepServiceImpl implements CepService {

    private final CepClient cepClient;

    private final LogConsultaRepository repository;

    @Override

    public CepResponse buscar(String cep) {

        try{
            log.info("Iniciando busca do CEP");
            CepResponse response = cepClient.buscarCep(cep);
            log.info("CEP {} encontrado", cep);

            LogConsulta log_consulta = LogConsulta.builder()
                    .cep(cep)
                    .dataHoraConsulta(LocalDateTime.now())
                    .respostaConsultaJson(response.toString())
                    .build();

            repository.save(log_consulta);

            log.info("Consulta do CEP {} registrada no banco", cep);

            return response;
        } catch (FeignException.NotFound e) {
            log.info("O CEP {} não foi encontrado", cep);
            throw new CepNaoEncontradoException(cep);
        } catch (FeignException e) {

        log.error("Erro ao consultar CEP {}", cep, e);

        throw new ServicoCepIndisponivelException();
    }

    }
}
