# balcao-de-chamados

uma API simples pra abrir, listar e atualizar chamados.

eu fiz esse projeto pra brincar com um dominio bem comum sem deixar ele virar um monstro. tem prioridade, status, filtro e teste de controller, que ja da pra mostrar a estrutura inteira sem precisar de mil entidades.

## o que tem aqui

- Java 17 + Spring Boot
- API REST com DTOs
- validacao com Bean Validation
- persistencia com Spring Data JPA
- H2 pra rodar local sem instalar banco
- testes com MockMvc

## requisitos

- Java 17 ou mais novo
- Maven 3.9+ ou o wrapper do projeto (`./mvnw`)
- um terminal normal pra rodar os comandos

## como funciona

o fluxo e bem direto: o controller recebe um JSON, valida os campos obrigatorios, transforma a entrada em uma entidade `Chamado` e salva no banco via repository.

todo chamado nasce com status `ABERTO`. depois da pra consultar a fila inteira, filtrar por status ou mudar o status de um chamado especifico. a resposta volta em DTO, entao a API nao expoe a entidade do banco direto.

## rodando

```bash
./mvnw spring-boot:run
```

## testes

```bash
./mvnw test
```

## endpoints

- `POST /api/chamados`
- `GET /api/chamados`
- `GET /api/chamados?status=ABERTO`
- `PATCH /api/chamados/{id}/status`

## notas

chamado e um dominio meio batido, mas funciona bem pra treinar API REST, validacao, persistencia e teste sem inventar complexidade so pra parecer maior.
