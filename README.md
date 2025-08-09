# Fórum Hub - Backend Challenge (Minimal)

Projeto Spring Boot de exemplo criado automaticamente para o desafio "Fórum Hub".

## Como executar

1. Instale o JDK 17 e Maven.
2. No diretório do projeto, rode:
```
mvn spring-boot:run
```
3. O servidor irá rodar em `http://localhost:8080`.

## Endpoints principais

- `POST /auth/register` -> body `{ "username": "...", "password":"...", "displayName":"..." }`
- `POST /auth/login` -> body `{ "username":"...", "password":"..." }` retorna `{ "token": "..." }`
- `GET /topicos` -> lista todos os tópicos
- `GET /topicos/{id}` -> obtém um tópico
- `POST /topicos` -> cria tópico (requer header `Authorization: Bearer <token>`)
- `PUT /topicos/{id}` -> atualiza tópico (apenas autor)
- `DELETE /topicos/{id}` -> deleta tópico (apenas autor)

## Observações
- Utiliza H2 in-memory para facilitar testes.
- Autenticação com JWT simples (io.jsonwebtoken).
- Este projeto é um ponto de partida: ajuste validações, DTOs e tratamentos de erro conforme necessário.
