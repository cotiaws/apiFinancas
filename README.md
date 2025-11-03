# 💰 API de Finanças

## 📖 Descrição do Projeto
A **API de Finanças** é uma aplicação desenvolvida em **[Spring Boot](https://spring.io/projects/spring-boot)** que tem como objetivo o **controle financeiro pessoal e empresarial**, permitindo o gerenciamento de **categorias** e **movimentações financeiras** (contas a pagar e a receber).  

Tecnologias e recursos utilizados:  
- **[Spring Boot](https://spring.io/projects/spring-boot)** – Framework principal da aplicação  
- **[Spring Data JPA](https://spring.io/projects/spring-data-jpa)** – Acesso e persistência de dados  
- **[PostgreSQL](https://www.postgresql.org/)** – Banco de dados relacional  
- **[JWT (JSON Web Token)](https://jwt.io/)** – Autenticação e autorização seguras  
- **[Swagger](https://swagger.io/)** – Documentação interativa da API  
- **[Lombok](https://projectlombok.org/)** – Redução de código boilerplate  
- **[Docker](https://www.docker.com/)** – Containerização da aplicação e banco de dados  
- **[CORS](https://developer.mozilla.org/pt-BR/docs/Web/HTTP/CORS)** – Permissão de acesso para frontends externos  

---

## 🏗️ Organização do Projeto
A aplicação segue os princípios da **Arquitetura Limpa**, separando regras de negócio de detalhes técnicos:  

- **Entities** → Representam os dados principais do sistema: `Categoria` e `Movimentacao`  
- **Repositories** → Interfaces do Spring Data JPA responsáveis por persistência e consultas  
- **Services** → Contêm as regras de negócio, como cálculo de saldo e filtros por data ou categoria  
- **Controllers** → Endpoints REST que expõem os serviços da API  
- **DTOs** → Classes de requisição (*request*) e resposta (*response*)  
- **Configurations** → Configurações de Swagger, CORS e segurança  
- **Exceptions** → Tratamento centralizado de erros e mensagens amigáveis  

---

## 🧾 Entidades Principais

### 🏷️ Categoria
Representa o tipo da movimentação financeira.  
Exemplo: “Aluguel”, “Salário”, “Luz”, “Vendas”.  

Campos principais:  
- `id` → Identificador único  
- `nome` → Nome da categoria  

### 💸 Movimentacao
Representa uma operação financeira registrada no sistema.  

Campos principais:  
- `id` → Identificador único  
- `descricao` → Descrição da movimentação  
- `valor` → Valor monetário  
- `data` → Data de vencimento ou pagamento  
- `tipo` → Enum: `RECEITA` ou `DESPESA`  
- `categoria` → Associação com a entidade Categoria  

---

## 🐳 Execução com Docker

### 🧩 Pré-requisitos
- [Docker](https://www.docker.com/get-started) instalado  
- [Docker Compose](https://docs.docker.com/compose/) configurado  

### ▶️ Passos para execução
1. Clone o repositório:  
   ```bash
   git clone https://github.com/seuusuario/apiFinancas.git
   cd apiFinancas
   ```
2. Suba os containers:  
   ```bash
   docker-compose up -d
   ```
3. Acesse os serviços:  
   - API: [http://localhost:8083](http://localhost:8080)  
   - Swagger: [http://localhost:8083/swagger-ui.html](http://localhost:8080/swagger-ui.html)  

---
