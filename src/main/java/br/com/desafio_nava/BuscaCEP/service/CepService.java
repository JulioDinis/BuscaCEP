package br.com.desafio_nava.BuscaCEP.service;

import br.com.desafio_nava.BuscaCEP.dto.CepResponse;

public interface CepService {
    CepResponse buscar(String cep);
}
