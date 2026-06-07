package br.com.desafio_nava.BuscaCEP.repository;

import br.com.desafio_nava.BuscaCEP.entity.LogConsulta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface LogConsultaRepository extends JpaRepository<LogConsulta, Integer> {
    List<LogConsulta> findLogByCep(String cep);

    List<LogConsulta> findTop10ByOrderByDataHoraConsultaDesc();

    List<LogConsulta> findByDataHoraConsultaBetween(LocalDateTime inicio, LocalDateTime fim);

    @Query("SELECT l.cep FROM LogConsulta l GROUP BY l.cep ORDER BY COUNT(l) DESC LIMIT 1 ")
    String buscarCepMaisConsultado();

    @Query("SELECT COUNT(DISTINCT l.cep) FROM LogConsulta l")
    Long contarCEPsDiferentes();

    Long countByDataHoraConsultaAfter(LocalDateTime data);
}
