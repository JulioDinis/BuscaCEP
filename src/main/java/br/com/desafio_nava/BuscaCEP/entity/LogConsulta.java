package br.com.desafio_nava.BuscaCEP.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "log_consulta")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LogConsulta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cep;

    private LocalDateTime dataHoraConsulta;

    @Column(columnDefinition = "TEXT")
    private String respostaConsultaJson;
}
