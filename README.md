# 🛒 Lojinha API

Uma API REST desenvolvida com **Java 21** e **Spring Boot** com foco em aprendizado das principais tecnologias utilizadas no desenvolvimento Backend Java moderno.

O projeto foi construído seguindo boas práticas de arquitetura, segurança, persistência de dados, testes e conteinerização.

---

# 🚀 Tecnologias utilizadas

* Java 21
* Spring Boot 3
* Spring Web
* Spring Data JPA
* Hibernate
* Spring Security
* JWT (JSON Web Token)
* Bean Validation
* PostgreSQL
* Flyway
* Docker
* Docker Compose
* Maven
* JUnit 5
* Mockito

---

# 📁 Arquitetura

```
src/main/java/com/lojinha/app

├── auth
│   ├── controller
│   ├── dto
│   ├── model
│   ├── repository
│   ├── security
│   └── service
│
├── common
│   └── exception
│
├── config
│
├── produto
│   ├── controller
│   ├── dto
│   ├── model
│   ├── repository
│   └── service
│
└── AppApplication
```

A aplicação segue a arquitetura em camadas:

* Controller
* Service
* Repository
* Model (Entity)
* DTO

---

# ✅ Funcionalidades

## Produtos

* Criar produto
* Listar produtos
* Buscar produto por ID
* Atualizar produto
* Remover produto

### Extras

* Busca por nome
* Paginação
* Ordenação

---

## Autenticação

* Cadastro de usuário
* Login
* Geração de JWT
* Autorização baseada em Roles
* Rotas protegidas com Spring Security

---

## Banco de dados

* PostgreSQL
* Controle de versões do banco utilizando Flyway

---

## Testes

Testes unitários utilizando:

* JUnit 5
* Mockito

Foram criados testes para:

* ProdutoService
* AuthService
* JwtService

---

# 🐳 Executando com Docker

## Clone o projeto

```
git clone https://github.com/carlosjeferson/lojinha-api.git

cd lojinha-api
```

---

## Crie o arquivo .env

Utilize o arquivo `.env.example` como base.

Exemplo:

```env
DB_URL=jdbc:postgresql://postgres:5432/lojinha
DB_USERNAME=admin
DB_PASSWORD=admin

JWT_SECRET=sua-chave-secreta-com-pelo-menos-32-caracteres
```

---

## Execute

```
docker compose up --build
```

A aplicação ficará disponível em:

```
http://localhost:8081
```

---

# 🔐 Autenticação

## Registrar usuário

POST

```
/auth/register
```

Body

```json
{
  "email": "admin@loja.com",
  "password": "123456"
}
```

---

## Login

POST

```
/auth/login
```

Body

```json
{
  "email": "admin@loja.com",
  "password": "123456"
}
```

Resposta

```json
{
  "token": "JWT..."
}
```

Utilize o token no header:

```
Authorization: Bearer SEU_TOKEN
```

---

# 📦 Endpoints

| Método | Endpoint       | Protegido |
| ------ | -------------- | --------- |
| POST   | /auth/register | ❌         |
| POST   | /auth/login    | ❌         |
| GET    | /produtos      | ✅         |
| GET    | /produtos/{id} | ✅         |
| POST   | /produtos      | ✅         |
| PUT    | /produtos/{id} | ✅         |
| DELETE | /produtos/{id} | ✅         |

---

# 🛠️ Variáveis de ambiente

| Variável    | Descrição                                  |
| ----------- | ------------------------------------------ |
| DB_URL      | URL do PostgreSQL                          |
| DB_USERNAME | Usuário do banco                           |
| DB_PASSWORD | Senha do banco                             |
| JWT_SECRET  | Chave utilizada para assinar os tokens JWT |

---

# 🎯 Objetivo do projeto

Este projeto foi desenvolvido com foco em aprendizado prático de desenvolvimento Backend Java, utilizando tecnologias amplamente empregadas no mercado.

Durante o desenvolvimento foram estudados conceitos como:

* Spring Boot
* REST API
* JPA/Hibernate
* Flyway
* Docker
* Spring Security
* JWT
* Testes Unitários
* Boas práticas de arquitetura

---

# 👨‍💻 Autor

**Carlos Jefferson**
