package br.com.desafio_nava.BuscaCEP.controller;

import br.com.desafio_nava.BuscaCEP.dto.CepResponse;
import br.com.desafio_nava.BuscaCEP.service.CepService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cep")
@AllArgsConstructor
public class CepController {
    private final CepService cepService;

    @GetMapping("/{cep}")
    public CepResponse buscarCep(@PathVariable String cep) {
        return cepService.buscar(cep);
    }
}
