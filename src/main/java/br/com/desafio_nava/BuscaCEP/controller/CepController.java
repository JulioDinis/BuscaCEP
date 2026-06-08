package br.com.desafio_nava.BuscaCEP.controller;

import br.com.desafio_nava.BuscaCEP.dto.CepResponse;
import br.com.desafio_nava.BuscaCEP.dto.ErroResponse;
import br.com.desafio_nava.BuscaCEP.service.CepService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cep")
@AllArgsConstructor
@Tag(name = "CEP", description = "Operações de consulta de CEP")
public class CepController {
    private final CepService cepService;

    @GetMapping("/{cep}")
    @Operation(summary = "Consulta um CEP")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "CEP encontrado",
                    content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = CepResponse.class),
                    examples = @ExampleObject(
                            value = """
                                    {
                                      "cep": "string",
                                      "logradouro": "string",
                                      "bairro": "string",
                                      "cidade": "string",
                                      "uf": "string"
                                    }
                                    """
                    )
    )),
            @ApiResponse(responseCode = "404", description = "CEP não encontrado",
                    content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ErroResponse.class),
                        examples = @ExampleObject(
                                value = """
                                {
                                  "codigo": "CEP_NAO_ENCONTRADO",
                                  "mensagem": "CEP não encontrado: 99999999"
                                }
                                """
                        )
            )),
            @ApiResponse(responseCode = "503", description = "Serviço indisponível",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErroResponse.class),
                            examples = @ExampleObject(
                                    value = """
                            {
                              "codigo": "SERVICO_INDISPONIVEL",
                              "mensagem": "Serviço de consulta de CEP indisponível"
                            }
                            """
                            )
                    ))
    })
    public CepResponse buscarCep(@PathVariable String cep) {
        cep = cep.replaceAll("\\D", "");
        return cepService.buscar(cep);
    }
}
