package br.com.desafio_nava.BuscaCEP.exception.advices;

import br.com.desafio_nava.BuscaCEP.dto.ErroResponse;
import br.com.desafio_nava.BuscaCEP.exception.CepNaoEncontradoException;
import br.com.desafio_nava.BuscaCEP.exception.ServicoCepIndisponivelException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler(CepNaoEncontradoException.class)
    public ResponseEntity<ErroResponse> handleCepNaoEncontrado(
            CepNaoEncontradoException ex) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErroResponse(
                        "CEP_NAO_ENCONTRADO",
                        ex.getMessage()
                ));
    }

    @ExceptionHandler(ServicoCepIndisponivelException.class)
    public ResponseEntity<ErroResponse> handleServicoCepIndisponivel(
            ServicoCepIndisponivelException ex) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErroResponse(
                        "SERVICO_INDISPONIVEL",
                        ex.getMessage()
                ));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResponse> handleException(Exception ex) {

        log.error("Erro não tratado", ex);

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErroResponse(
                        "ERRO_INTERNO",
                        "Ocorreu um erro interno"
                ));
    }
}
