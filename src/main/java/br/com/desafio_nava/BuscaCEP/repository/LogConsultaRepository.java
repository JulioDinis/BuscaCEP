package br.com.desafio_nava.BuscaCEP.repository;

import br.com.desafio_nava.BuscaCEP.entity.LogConsulta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LogConsultaRepository extends JpaRepository<LogConsulta, Integer> {
}
