# Reserva de salas

API REST e tela simples para criar, consultar e cancelar reservas.

## Requisitos

- Java 17+

## Executar

```bash
./mvnw spring-boot:run
```

Abra http://localhost:8080/.

## Testes

```bash
./mvnw test
```

## Endpoints

- `POST /reservas`
- `GET /reservas?sala=Sala%20A`
- `DELETE /reservas/{id}`

O H2 é em memória: os dados são apagados ao reiniciar.

## Com mais tempo

Eu adicionaria testes de integração HTTP, documentação OpenAPI e persistência configurável.
