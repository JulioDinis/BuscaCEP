package br.com.desafio_nava.BuscaCEP.controller;

import br.com.desafio_nava.BuscaCEP.dto.EstatisticasConsultasResponse;
import br.com.desafio_nava.BuscaCEP.entity.LogConsulta;
import br.com.desafio_nava.BuscaCEP.service.LogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/logs")
@AllArgsConstructor
@Tag(name = "LOGs", description = "Operações de consulta de Logs")
public class LogController {
    private final LogService service;

    @GetMapping
    public Page<LogConsulta> listar(
            @RequestParam(defaultValue = "1") int pagina,
            @RequestParam(defaultValue = "10") int quantidade,
            @RequestParam(defaultValue = "dataHoraConsulta") String classificar,
            @RequestParam(defaultValue = "desc") String ordem) {

        Pageable pageable = PageRequest.of(pagina, quantidade, Sort.by(Sort.Direction.fromString(ordem), classificar));

        return service.listar(pageable);
    }

    @GetMapping("/cep/{cep}")
    public List<LogConsulta> buscarPorCep(@PathVariable String cep) {
        return service.buscarPorCep(cep);
    }

    @GetMapping("/ultimas")
    public List<LogConsulta> buscarUltimas() {
        return service.buscarUltimas();
    }

    @GetMapping("/logs/periodo")
    public List<LogConsulta> buscarPorPeriodo(
            @Parameter(description = "Data inicial", example = "05/06/2026")
            @RequestParam @DateTimeFormat(pattern = "dd/MM/yyyy") LocalDate inicio,
            @Parameter(description = "Data final", example = "08/06/2026")
            @RequestParam @DateTimeFormat(pattern = "dd/MM/yyyy") LocalDate fim) {

        return service.buscarPorPeriodo(inicio.atStartOfDay(), fim.atTime(LocalTime.MAX)
        );
    }

    @GetMapping("/estatisticas")
    @Operation(
            summary = "Retorna estatísticas das consultas realizadas",
            description = "Informa total de consultas, quantidade de CEPs distintos e CEP mais consultado"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Estatísticas obtidas com sucesso"
    )
    public EstatisticasConsultasResponse obterEstatisticas() {
        return service.obterEstatisticas();
    }
}
