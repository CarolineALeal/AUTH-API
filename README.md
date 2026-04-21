# Auth API - Spring Boot + JWT

API de autenticação construída com Spring Boot, utilizando JWT para autenticação e Spring Security para controle de acesso. O projeto segue arquitetura em camadas e boas práticas de desenvolvimento backend.

## Tecnologias utilizadas

Java 17  
Spring Boot 3  
Spring Security  
JWT (JSON Web Token)  
Spring Data JPA  
PostgreSQL  
Docker & Docker Compose  
Swagger / OpenAPI  
Maven

## Funcionalidades

Autenticação:
- Cadastro de usuário com validação de email único
- Login com geração de token JWT
- Senhas criptografadas com BCrypt
- Autenticação stateless

Usuário:
- Endpoint protegido /me que retorna dados do usuário autenticado

Arquitetura:
- Controller → Service → Repository
- DTOs para entrada e saída de dados
- Padronização de respostas com ApiResponse
- Tratamento global de exceções

## Segurança

- Spring Security configurado com JWT
- Filtro customizado JwtAuthFilter
- Rotas públicas:
    - /auth/register
    - /auth/login
    - Swagger UI

- Rotas protegidas:
    - /me

## Endpoints

### Registro de usuário

POST /auth/register

Request:
{
"name": "Usuario Teste",
"email": "teste@email.com",
"password": "123456"
}

Response:
{
"success": true,
"data": {
"id": 1,
"name": "Usuario Teste",
"email": "teste@email.com"
},
"message": "Usuário criado com sucesso"
}

### Login

POST /auth/login

Request:
{
"email": "teste@email.com",
"password": "123456"
}

Response:
{
"success": true,
"data": {
"token": "jwt.token.aqui"
},
"message": "Login realizado com sucesso"
}

### Usuário autenticado

GET /me  
Authorization: Bearer {token}

Response:
{
"success": true,
"data": {
"id": 1,
"name": "Usuario Teste",
"email": "teste@email.com"
},
"message": "Usuário autenticado com sucesso"
}

## Rodando com Docker

Subir o projeto:
docker compose up --build -d

Parar containers:
docker compose down

## Rodando localmente

./mvnw spring-boot:run

## Banco de dados

PostgreSQL executando via Docker Compose.

## Swagger

http://localhost:8080/swagger-ui/index.html

## Conceitos aplicados

Arquitetura em camadas (Controller, Service, Repository)  
Autenticação stateless com JWT  
Filtros no Spring Security  
DTOs para isolamento de domínio  
Tratamento global de exceções  
Padronização de responses  
Containerização com Docker

## Autor

Caroline Leal