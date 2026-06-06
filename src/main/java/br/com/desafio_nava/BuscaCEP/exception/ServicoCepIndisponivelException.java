package br.com.desafio_nava.BuscaCEP.exception;

public class ServicoCepIndisponivelException extends RuntimeException {

    public ServicoCepIndisponivelException() {
        super("Serviço de consulta de CEP indisponível");
    }
}