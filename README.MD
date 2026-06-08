# Consulta CEP API

API REST desenvolvida com Spring Boot para consulta de CEP em uma API externa mockada via WireMock, com persistência do histórico de consultas realizadas com sucesso em banco de dados PostgreSQL.
## Objetivo

A aplicação permite consultar informações de um CEP através de uma API externa e registrar todas as consultas realizadas com sucesso para fins de auditoria e estatísticas.

---

# Arquitetura da Solução

## Diagrama de Componentes


![Diagrama de Componentes](docs/imagens/componentes.png)
O diagrama apresenta os principais componentes da aplicação, suas dependências e integrações externas.
---

## Diagrama de Sequência - Buscar Cep

![Diagrama de Sequencia](docs/imagens/sequencia.png)
O fluxo demonstra o processamento de uma consulta de CEP, desde a requisição do cliente até a persistência do log da consulta.

---

## Principais Características

- Arquitetura em camadas (Controller, Service e Repository)
- Integração com API externa mockada utilizando WireMock
- Persistência de logs de consultas em PostgreSQL
- Documentação automática via OpenAPI/Swagger
- Containers Docker para banco de dados e API mockada
- Paginação e ordenação dos logs
- Endpoint de estatísticas das consultas realizadas

# Tecnologias Utilizadas

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- PostgreSQL
- Lombok
- OpenAPI (Swagger)
- Maven
- Docker

---

# Estrutura do Projeto

```text
src/main/java
│
├── client
├── config
├── controller
├── dto
├── entity
├── exception
├── repository
└── service
```

---

# Executando com Docker

A aplicação utiliza containers Docker para disponibilizar os serviços necessários ao funcionamento da API.
## Serviços Disponíveis

| Serviço               | Porta |
| --------------------- | ----- |
| PostgreSQL            | 5432  |
| Mock API CEP          | 8081  |
| Aplicação Spring Boot | 8080  |


## Subindo os containers
(É necessário que o Docker esteja em execução na máquina.) <br>
Na raiz do projeto execute:

```bash
docker-compose up -d
```

Verificar containers em execução:

```bash
docker ps
```

## Banco de Dados

Após a inicialização, o PostgreSQL estará disponível em:

```text
localhost:5432
```

Configurações padrão:

```text
Database: cepdb
Usuário: postgres
Senha: 123456
```

## API Mock de CEP

A API simulada de CEP estará disponível em:

```text
http://localhost:8081
```

Exemplo de consulta:

```http
GET http://localhost:8081/v1/cep/19470013
```

## Executando a Aplicação

Após subir os containers:

```bash
mvn spring-boot:run
```

A aplicação ficará disponível em:

```text
http://localhost:8080
```

## Swagger

Após iniciar a aplicação, a documentação interativa estará disponível em:

- Swagger UI: http://localhost:8080/swagger-ui/index.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs


## CEPS Disponíveis no Mock para consulta

| CEP         | Cidade                                  |
|-------------|-----------------------------------------|
| 19470013    | Presidente Epitácio - Rua Florianopolis |
| 01001000    | São Paulo - Praça da Sé                 |
| 20040020    | Rio de Janeiro - Rua da Assembleia      |
| 30140071    | Belo Horizonte - Avenida Afonso Pena    |

# Endpoints

## Consultar CEP

```http
GET /cep/{cep}
```

### Exemplo

```http
GET /cep/19010000
```

### Resposta

```json
{
  "cep": "19010-013",
  "logradouro": "Rua Florianopolis",
  "bairro": "Centro",
  "localidade": "Presidente Epitácio",
  "uf": "SP"
}
```

---

## Listar Logs

```http
GET /logs
```

### Parâmetros

| Parâmetro | Descrição                                      |
|-----------|------------------------------------------------|
| page      | Página                                         |
| size      | Quantidade por página                          |
| sort      | Campo de ordenação                             |
| direction | Ordem: desc -> Descedente ou asc -> Ascendente |

### Exemplo

```http
GET /logs?page=1&size=10&sort=dataHoraConsulta&direction=desc
```

---

## Buscar Logs por Período

```http
GET /logs/periodo
```

### Exemplo

```http
GET /logs/periodo?inicio=05/06/2026&fim=08/06/2026
```

---

## Estatísticas

```http
GET /logs/estatisticas
```

### Exemplo de retorno

```json
{
  "totalConsultas": 152,
  "cepsDistintos": 1,
  "cepMaisConsultado": "19470013",
  "consultasHoje": 12,
  "consultasUltimos7Dias": 48
}
```

---

# Modelo de Dados

## LogConsulta

| Campo                | Tipo          |
|----------------------|---------------|
| id                   | Long          |
| cep                  | String        |
| dataHoraConsulta     | LocalDateTime |
| respostaConsultaJson | TEXT          |

---

# Testes

Executar todos os testes:

```bash
mvn test
```
--- 

# Considerações

Este projeto foi desenvolvido como solução para um desafio técnico, demonstrando boas práticas de desenvolvimento de APIs REST utilizando Spring Boot, integração com serviços externos, persistência de dados e documentação automatizada.
