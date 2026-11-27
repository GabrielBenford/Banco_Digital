# 🏦 Digital Bank System

<p align="center">
  <strong>API REST de um sistema bancário digital desenvolvido com Java e Spring Boot

---

## 📌 Sobre o projeto

O **Digital Bank System** é uma aplicação backend desenvolvida para simular operações essenciais de uma plataforma bancária digital.

O projeto foi desenvolvido com foco em boas práticas de desenvolvimento backend, organização em camadas, autenticação e autorização, persistência de dados, tratamento global de exceptions, idempotência, testes e execução utilizando containers Docker.

A aplicação possui funcionalidades relacionadas a:

- 👤 Gerenciamento de usuários
- 🔐 Autenticação utilizando JWT
- 🏦 Gerenciamento de contas bancárias
- 💸 Operações PIX
- 📊 Processamento de transações
- 🔑 Autenticação e autorização com Spring Security
- 🗄️ Persistência utilizando PostgreSQL
- 🐳 Containerização utilizando Docker e Docker Compose
- 🔄 Controle de idempotência em operações sensíveis

---

## 🎯 Objetivos do projeto

Os principais objetivos durante o desenvolvimento foram:

- Desenvolver uma API REST utilizando Java e Spring Boot
- Aplicar arquitetura em camadas
- Implementar autenticação e autorização utilizando Spring Security
- Trabalhar com autenticação baseada em JWT
- Utilizar PostgreSQL para persistência dos dados
- Aplicar JPA/Hibernate no acesso ao banco de dados
- Utilizar DTOs para entrada e saída de dados
- Implementar validação das requisições
- Trabalhar com tratamento de exceções
- Desenvolver testes automatizados
- Utilizar Docker para padronizar o ambiente
- Aplicar conceitos de idempotência em operações financeiras

---
# 🛠️ Tecnologias utilizadas

## 🔹 Backend

☕  Java 21

🌱 Spring Boot

🌐 Spring Web MVC

🗄️ Spring Data JPA

🔐 Spring Security

🧩 Hibernate



## 🔹 Autenticação

🔑 JWT

🔐 Spring Security


## 🔹 Banco de dados

🐘 PostgreSQL

## 🔹 Testes

🧪 JUnit / Spring Boot Test

🎭 Mockito

## 🔹 Devops

🐳 Docker

🐳 Docker Compose

## 🔹 Build

📦 Maven



# 🚀 Como funciona o projeto

##  Autenticação

A API possui fluxo de cadastro e autenticação de usuários utilizando **Spring Security + JWT**.

Fluxo:

```text
Cliente
   │
   ▼
POST /v5/digital-bank/auth/register(Cria o usuário)
   │
   ▼
POST /v5/digital-bank/auth/login(O usuário faz o login do sistema)
   │
   ▼
Spring Security
   │
   ▼
Validação das credenciais (O Spring faz a validação)
   │
   ▼
TokenService (Um token é criado)
   │
   ▼
JWT  (O usuário copia esse token no Bareer Toke)
   │
   ▼
Cliente autenticado
```




## Contas

```
POST /v2/digital-bank/account

Uma vez autenticado, o usuário pode criar quantas contas quiser
que vão estar vinculadas a ele através de seu id. 
```

## Pix
```
POST /v3/digital-bank/pix/accounts/{accountId}

Agora que o usuário criou sua conta, ele precisa criar sua chave-pix utilizando o id da sua conta.
Cada chave pix deve ser única para cada conta.
```
## Transações
```
POST /v4/digital-bank/transaction/{id}/pix

Para enviar um pix para outro usuário, basta colocar o id da conta do usuário,
sua chave-pix e a quantidade de dinheiro que você queira enviar.

Toda transferência exige o header Idempotency-Key com um identificador único
gerado pelo cliente (ex.: um UUID) para cada operação.

Exemplo:
POST /v4/digital-bank/transaction/1/pix?amount=50.00
Idempotency-Key: 3f6c1b2a-8d4e-4c7a-9b1f-0e2d5a6c7b8d
{ "chavePix": "jane.doe@example.com" }

```
# Segurança

## Idempotência

Para não haver transações duplicadas quando o usuário clica duas vezes em "enviar" ou quando a rede reenvia a requisição, cada transferência Pix exige o header `Idempotency-Key`, gerado pelo cliente uma única vez por operação.

Como funciona:
1. Antes de mexer em qualquer saldo, a API procura a chave no banco.
2. Se a chave já foi usada para a mesma conta e o mesmo valor, a API não debita de novo e apenas devolve o comprovante que já estava salvo.
3. Se a chave já foi usada para uma transferência diferente, a API responde `409 Conflict`.
4. A coluna `idempotency_key` tem constraint `UNIQUE`, e a transação é gravada antes da atualização dos saldos. Assim, se duas requisições com a mesma chave chegarem ao mesmo tempo, o banco barra a segunda, o `@Transactional` desfaz tudo e a API responde `409 Conflict`.

# Arquitetura do Projeto
```
---
     src    
     ┣ main
        ┣java
     ┃    ┣ controllers
     ┃    ┣ services
     ┃    ┣ repositories
     ┃    ┣ entities
     ┃    ┣ dtos
     ┃    ┣ enums
     ┃  ┃ ┣ mapper
     ┃    ┣  exceptions
     ┃  ┃ ┗ config
     ┃  ┗ resources
     ┣ test
        ┗ java
             ┗serviceTest
       ┗ resources
```






# 🐳 Executando com Docker

## Clone o projeto

```bash
git clone https://github.com/GabrielBenford/Digital_Bank_System.git
```

## Execute os containers

```bash
docker-compose up --build
```

---

# ▶️ Executando Localmente

## Pré-requisitos
- Java 21
- Maven
- Docker

## Rodando aplicação

```bash
mvn spring-boot:run
```
# 🧪 Executando Testes

```bash
./mvnw test
```
---
# 📬 Endpoints Principais

## 🔹 User
- GET /user/{id}
- PUT /user/{id}
- DELETE /user/{id}
  
## 🔹 Account
- GET /account/{id}
- POST /account
- PUT /account/{id}
- DELETE /account/{id}

## 🔹 Pix
- POST /accounts/{accountId}
  
## 🔹 Transaction
- POST transaction/{id}/pix
  
## 🔹 Authentication
- POST auth/register
- POST auth/login 
---
# 👨‍💻 Autor

Desenvolvido por Gabriel Benford

LinkedIn:
```bash
https://www.linkedin.com/in/gabriel-loureiro-benford/
```

GitHub:
```bash
https://github.com/GabrielBenford
```
