package br.com.desafio_nava.BuscaCEP.client;

import br.com.desafio_nava.BuscaCEP.dto.CepResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "cepClient",
        url = "${cep.api.url}"
)
public interface CepClient {
    @GetMapping("/v1/cep/{cep}")
    CepResponse buscarCep(@PathVariable String cep);
}
