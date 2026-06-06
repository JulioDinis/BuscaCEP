CREATE TABLE log_consulta(
    id BIGSERIAL PRIMARY KEY,
    cep VARCHAR(8) NOT NULL,
    data_hora_consulta TIMESTAMP NOT NULL,
    resposta_consulta_json TEXT NOT NULL
)