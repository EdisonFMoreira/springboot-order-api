# Spring Boot Order API

API de Web Services RESTful desenvolvida com Java, Spring Boot e JPA/Hibernate. Este projeto implementa um modelo de domínio completo de e-commerce (usuários, pedidos, itens de pedido, produtos, categorias e pagamentos) utilizando arquitetura em camadas.

## Tecnologias Utilizadas
* **Java** (17+)
* **Spring Boot** (Web, Data JPA)
* **Hibernate**
* **Banco de Dados H2** (Ambiente de testes)
* **PostgreSQL** (Ambiente de produção)
* **Gradle**
* **Postman** (Testes de requisições da API)

## Arquitetura do Projeto
O sistema segue o padrão de arquitetura em camadas do Spring Boot:
* **Camada de Recursos (`resources`):** Controladores REST responsáveis por receber e responder requisições HTTP.
* **Camada de Serviço (`services`):** Regras de negócio e tratamento de exceções.
* **Camada de Acesso a Dados (`repositories`):** Comunicação com o banco de dados usando Spring Data JPA.
* **Camada de Domínio (`entities`):** Entidades JPA e mapeamentos relacionais.

## Modelo de Domínio
O sistema gerencia as seguintes entidades principais e seus relacionamentos:
* **User** (1) ─── (*) **Order** (1) ─── (0..1) **Payment**
* **Order** (1) ─── (*) **OrderItem** (*) ─── (1) **Product**
* **Product** (*) ─── (*) **Category**

## Principais Endpoints

### Usuários (`/users`)
* `GET /users` - Lista todos os usuários
* `GET /users/{id}` - Busca um usuário por ID
* `POST /users` - Cadastra um novo usuário
* `PUT /users/{id}` - Atualiza os dados de um usuário existente
* `DELETE /users/{id}` - Remove um usuário

### Pedidos (`/orders`)
* `GET /orders` - Lista todos os pedidos
* `GET /orders/{id}` - Busca um pedido por ID

### Produtos e Categorias (`/products` e `/categories`)
* `GET /products` - Lista todos os produtos
* `GET /products/{id}` - Busca um produto por ID
* `GET /categories` - Lista todas as categorias
* `GET /categories/{id}` - Busca uma categoria por ID

## Como Executar Localmente
1. Clone este repositório:
   ```bash
   git clone https://github.com/EdisonFMoreira/springboot-order-api
   ```
2. Abra o projeto na sua IDE Java de preferência (IntelliJ IDEA, Eclipse ou VS Code).
3. Execute a classe principal `CourseApplication.java`.
4. Acesse a API em `http://localhost:8080` ou abra o console do banco H2 em `http://localhost:8080/h2-console`.

---
*Projeto desenvolvido durante o curso Java COMPLETO (Programação Orientada a Objetos + Projetos) do Prof. Nélio Alves.*
